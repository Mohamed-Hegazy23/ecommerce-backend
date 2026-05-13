package com.radi.demo7.controller;

import com.radi.demo7.service.ProductService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/add-product")
public class AddProductServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {

        String token = request.getParameter("token");
        String username = (String) request.getAttribute("user");
        String name = request.getParameter("name");
        String description = request.getParameter("description");
        String priceText = request.getParameter("price");

        try {
            if (!ProductService.isAdmin(username)) {
                response.sendRedirect("error.jsp?message=not_admin&token=" + token);
                return;
            }

            if (name == null || priceText == null || name.isBlank() || priceText.isBlank()) {
                response.sendRedirect("add-product.jsp?error=empty&token=" + token);
                return;
            }

            ProductService.addProduct(name, description, Float.parseFloat(priceText));
            response.sendRedirect("ProductsMain?token=" + token);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp?token=" + token);
        }
    }
}
