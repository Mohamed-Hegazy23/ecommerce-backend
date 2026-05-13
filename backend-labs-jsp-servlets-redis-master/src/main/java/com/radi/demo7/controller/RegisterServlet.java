package com.radi.demo7.controller;

import com.radi.demo7.service.ProductService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {

        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            if (username == null || email == null || password == null ||
                    username.isBlank() || email.isBlank() || password.isBlank()) {
                response.sendRedirect("register.jsp?error=empty");
                return;
            }

            boolean created = ProductService.registerUser(username, email, password);

            if (created) {
                response.sendRedirect("login.jsp?registered=true");
            } else {
                response.sendRedirect("register.jsp?error=exists");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }
}
