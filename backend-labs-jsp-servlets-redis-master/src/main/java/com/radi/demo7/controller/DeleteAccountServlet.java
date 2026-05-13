package com.radi.demo7.controller;

import com.radi.demo7.service.ProductService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/delete-account")
public class DeleteAccountServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {

        String username = (String) request.getAttribute("user");
        String token = request.getParameter("token");

        try {
            if (username == null) {
                response.sendRedirect("login.jsp");
                return;
            }

            ProductService.deleteUser(username);

            HttpSession session = request.getSession(false);
            if (session != null) session.invalidate();

            response.sendRedirect("login.jsp?accountDeleted=true");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp?token=" + token);
        }
    }
}
