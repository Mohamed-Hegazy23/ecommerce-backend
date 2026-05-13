package com.radi.demo7.controller;

import com.radi.demo7.service.ProductService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/delete-product")
public class DeleteProductServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {

        String token = request.getParameter("token");
        String username = (String) request.getAttribute("user");

        try {
            if (!ProductService.isAdmin(username)) {
                response.sendRedirect("error.jsp?message=not_admin&token=" + token);
                return;
            }

            ProductService.deleteProduct(Integer.parseInt(request.getParameter("id")));
            response.sendRedirect("ProductsMain?token=" + token);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp?token=" + token);
        }
    }
}
