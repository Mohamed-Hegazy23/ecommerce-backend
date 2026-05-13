package com.radi.demo7.controller;

import com.radi.demo7.service.ProductService;
import com.radi.demo7.model.Product;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/ProductsMain")
public class ProductsMain extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        String token = request.getParameter("token");
        String user = (String) request.getAttribute("user");

        long start = System.currentTimeMillis();
        List<Product> data;
        boolean isAdmin = false;

        try {
            data = ProductService.getProductList(user);
            isAdmin = ProductService.isAdmin(user);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp?token=" + token);
            return;
        }

        System.out.println("DB CALL TIME: " + (System.currentTimeMillis() - start) + " ms");

        request.setAttribute("data", data);
        request.setAttribute("isAdmin", isAdmin);

        RequestDispatcher rs = request.getRequestDispatcher("display-products.jsp");
        rs.forward(request, response);
    }
}
