package com.example;

import entity.ProductsDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/products/read")
public class ProductReadServlet extends HttpServlet {

    private final ProductsDAO dao = new ProductsDAO();

    // Display all products from the Derby database.
    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        req.setAttribute("products", dao.getAll());

        req.getRequestDispatcher("/product_read.jsp")
                .forward(req, resp);
    }

    // Retrieve product records using HTTP POST.
    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        doGet(req, resp);
    }
}