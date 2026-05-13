package com.radi.demo7.controller;

import com.radi.demo7.service.ProductService;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/product-details")
public class ProductDetailsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        String token = request.getParameter("token");

        try {
            int productId = Integer.parseInt(request.getParameter("id"));

            request.setAttribute("product", ProductService.getProductById(productId));
            request.setAttribute("reviews", ProductService.getReviewsByProductId(productId));
            request.setAttribute("token", token);

            RequestDispatcher dispatcher = request.getRequestDispatcher("product-details.jsp");
            dispatcher.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp?token=" + token);
        }
    }
}
