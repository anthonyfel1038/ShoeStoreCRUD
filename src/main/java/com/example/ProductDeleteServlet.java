package com.example;

import entity.Products;
import entity.ProductsDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.Optional;

@WebServlet("/products/delete")
public class ProductDeleteServlet extends HttpServlet {

    private final ProductsDAO dao = new ProductsDAO();

    // Display the selected product before deletion.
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

        req.getRequestDispatcher("/product_delete.jsp")
                .forward(req, resp);
    }

    // Delete the selected product using HTTP POST.
    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws IOException {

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

        // Remove the product from the Derby database.
        dao.delete(product.get());

        // Return to the product inventory.
        resp.sendRedirect(req.getContextPath() + "/products");
    }
}