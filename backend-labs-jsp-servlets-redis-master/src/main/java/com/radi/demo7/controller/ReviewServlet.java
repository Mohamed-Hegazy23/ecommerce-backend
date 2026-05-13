package com.radi.demo7.controller;

import com.radi.demo7.service.ProductService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/add-review")
public class ReviewServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {

        String token = request.getParameter("token");
        String username = (String) request.getAttribute("user");

        try {
            int productId = Integer.parseInt(request.getParameter("productId"));
            int rating = Integer.parseInt(request.getParameter("rating"));
            String comment = request.getParameter("comment");

            if (comment == null || comment.isBlank()) {
                response.sendRedirect("product-details?id=" + productId + "&token=" + token + "&error=empty");
                return;
            }

            ProductService.addReview(username, productId, comment, rating);
            response.sendRedirect("product-details?id=" + productId + "&token=" + token);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp?token=" + token);
        }
    }
}
