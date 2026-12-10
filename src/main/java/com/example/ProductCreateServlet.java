package com.example;

import entity.Products;
import entity.ProductsDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/products/create")
public class ProductCreateServlet extends HttpServlet {

    private final ProductsDAO dao = new ProductsDAO();

    // Display the create product page.
    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        req.getRequestDispatcher("/product_create.jsp")
                .forward(req, resp);
    }

    // Insert a new product into the Derby database.
    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws IOException {

        req.setCharacterEncoding("UTF-8");

        String name = req.getParameter("name");
        String description = req.getParameter("description");
        String color = req.getParameter("color");

        double size;
        double price;

        // Validate numeric input.
        try {
            size = Double.parseDouble(req.getParameter("size"));
            price = Double.parseDouble(req.getParameter("price"));
        } catch (RuntimeException e) {
            resp.sendError(400, "Invalid size or price");
            return;
        }

        // Validate product details.
        if (name == null || name.isBlank()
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

        // Create the product object and save it.
        Products product = new Products(
                0, name, description, color, size, price
        );

        dao.insert(product);

        // Return to the product inventory.
        resp.sendRedirect(req.getContextPath() + "/products");
    }
}