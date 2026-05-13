package com.radi.demo7.controller;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.radi.demo7.service.ProductService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import redis.clients.jedis.Jedis;

import java.io.IOException;
import java.util.UUID;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String authType = request.getParameter("authType"); // "session" or "jwt"

        try {
            if (ProductService.validateUser(username, password)) {

                if ("session".equals(authType)) {
                    // Session-based: store in Redis, send cookie
                    String sessionId = UUID.randomUUID().toString();

                    try (Jedis jedis = new Jedis("localhost", 6379)) {
                        jedis.setex("session:" + sessionId, 1800, username); // 30 min
                    }

                    Cookie cookie = new Cookie("SESSION_ID", sessionId);
                    cookie.setPath("/");
                    cookie.setHttpOnly(true);
                    response.addCookie(cookie);
                    response.sendRedirect("ProductsMain");

                } else {
                    // JWT-based (default)
                    String token = JWT.create()
                            .withClaim("user", username)
                            .sign(Algorithm.HMAC256("secret"));
                    response.sendRedirect("ProductsMain?token=" + token);
                }

            } else {
                response.sendRedirect("login.jsp?error=invalid");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }
}
