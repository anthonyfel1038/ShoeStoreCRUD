package com.example;

import entity.Products;
import entity.ProductsDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.Optional;

@WebServlet("/products/update")
public class ProductUpdateServlet extends HttpServlet {

    private final ProductsDAO dao = new ProductsDAO();

    // Retrieve the selected product and display the update form.
    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        int id;

        try {
            id = Integer.parseInt(req.getParameter("id"));
        } catch (NumberFormatException e) {
            resp.sendError(400, "Invalid product ID");
            return;
        }

        Optional<Products> product = dao.get(id);

        if (product.isEmpty()) {
            resp.sendError(404, "Product not found");
            return;
        }

        req.setAttribute("product", product.get());

        req.getRequestDispatcher("/product_update.jsp")
                .forward(req, resp);
    }

    // Update the existing product using HTTP POST.
    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws IOException {

        req.setCharacterEncoding("UTF-8");

        int id;
        double size;
        double price;

        String name = req.getParameter("name");
        String description = req.getParameter("description");
        String color = req.getParameter("color");

        // Validate numeric input.
        try {
            id = Integer.parseInt(req.getParameter("id"));
            size = Double.parseDouble(req.getParameter("size"));
            price = Double.parseDouble(req.getParameter("price"));
        } catch (RuntimeException e) {
            resp.sendError(400, "Invalid product information");
            return;
        }

        // Validate all product fields.
        if (id <= 0
                || name == null || name.isBlank()
                || name.length() > 20
                || description == null
                || description.length() > 50
                || color == null || color.isBlank()
                || color.length() > 50
                || !Double.isFinite(size)
                || !Double.isFinite(price)
                || size <= 0 || price < 0
                || size > 99999999
                || price > 99999999) {

            resp.sendError(400, "Invalid product information");
            return;
        }

        // Verify that the product exists.
        if (dao.get(id).isEmpty()) {
            resp.sendError(404, "Product not found");
            return;
        }

        // Create an updated product object.
        Products product = new Products(
                id, name, description, color, size, price
        );

        // Save changes to the Derby database.
        dao.update(product);

        resp.sendRedirect(req.getContextPath() + "/products");
    }
}