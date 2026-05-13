package com.radi.demo7.dao;

import com.radi.demo7.model.Product;
import com.radi.demo7.util.DbConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductDao {

    // =========================
    // Get All Products from MySQL
    // =========================
    public static List<Product> getAllProducts() throws Exception {
        List<Product> products = new ArrayList<>();

        try (Connection connection = DbConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery("SELECT * FROM products")) {

            while (rs.next()) {
                products.add(new Product(
                        rs.getInt("id"),
                        rs.getFloat("price"),
                        rs.getString("name"),
                        rs.getString("description")
                ));
            }
        }
        return products;
    }

    // =========================
    // Get Product By ID
    // =========================
    public static Product getProductById(int productId) throws Exception {
        try (Connection connection = DbConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(
                     "SELECT * FROM products WHERE id=?")) {

            ps.setInt(1, productId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Product(
                        rs.getInt("id"),
                        rs.getFloat("price"),
                        rs.getString("name"),
                        rs.getString("description")
                );
            }
            return null;
        }
    }

    // =========================
    // Add Product
    // =========================
    public static void addProduct(String name, String description, float price) throws Exception {
        try (Connection connection = DbConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(
                     "INSERT INTO products(name, description, price) VALUES (?, ?, ?)")) {

            ps.setString(1, name);
            ps.setString(2, description);
            ps.setFloat(3, price);
            ps.executeUpdate();
        }
    }

    // =========================
    // Delete Product
    // =========================
    public static void deleteProduct(int productId) throws Exception {
        try (Connection connection = DbConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(
                     "DELETE FROM products WHERE id=?")) {

            ps.setInt(1, productId);
            ps.executeUpdate();
        }
    }

    // =========================
    // Validate User Login
    // =========================
    public static boolean validateUser(String username, String password) throws Exception {
        try (Connection connection = DbConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(
                     "SELECT * FROM users WHERE username=? AND password=?")) {

            ps.setString(1, username);
            ps.setString(2, password);
            return ps.executeQuery().next();
        }
    }

    // =========================
    // Register User
    // =========================
    public static boolean registerUser(String username, String email, String password) throws Exception {
        try (Connection connection = DbConnection.getConnection()) {

            PreparedStatement check = connection.prepareStatement(
                    "SELECT id FROM users WHERE username=? OR email=?");
            check.setString(1, username);
            check.setString(2, email);
            if (check.executeQuery().next()) return false;

            PreparedStatement ps = connection.prepareStatement(
                    "INSERT INTO users(username, email, password, role) VALUES (?, ?, ?, 'USER')");
            ps.setString(1, username);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.executeUpdate();
            return true;
        }
    }

    // =========================
    // Delete User
    // =========================
    public static void deleteUser(String username) throws Exception {
        try (Connection connection = DbConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(
                     "DELETE FROM users WHERE username=?")) {

            ps.setString(1, username);
            ps.executeUpdate();
        }
    }

    // =========================
    // Check Admin Role
    // =========================
    public static boolean isAdmin(String username) throws Exception {
        try (Connection connection = DbConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(
                     "SELECT role FROM users WHERE username=?")) {

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return "ADMIN".equalsIgnoreCase(rs.getString("role"));
            }
            return false;
        }
    }

    // =========================
    // Add Review
    // =========================
    public static void addReview(String username, int productId, String comment, int rating) throws Exception {
        try (Connection connection = DbConnection.getConnection()) {

            PreparedStatement getUser = connection.prepareStatement(
                    "SELECT id FROM users WHERE username=?");
            getUser.setString(1, username);
            ResultSet rs = getUser.executeQuery();
            if (!rs.next()) throw new RuntimeException("User not found");
            int userId = rs.getInt("id");

            PreparedStatement ps = connection.prepareStatement(
                    "INSERT INTO reviews(user_id, product_id, comment, rating) VALUES (?, ?, ?, ?)");
            ps.setInt(1, userId);
            ps.setInt(2, productId);
            ps.setString(3, comment);
            ps.setInt(4, rating);
            ps.executeUpdate();
        }
    }

    // =========================
    // Get Reviews by Product
    // =========================
    public static List<Map<String, Object>> getReviewsByProductId(int productId) throws Exception {
        List<Map<String, Object>> reviews = new ArrayList<>();

        try (Connection connection = DbConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(
                     "SELECT r.comment, r.rating, u.username " +
                     "FROM reviews r JOIN users u ON r.user_id = u.id " +
                     "WHERE r.product_id=? ORDER BY r.id DESC")) {

            ps.setInt(1, productId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Map<String, Object> review = new HashMap<>();
                review.put("username", rs.getString("username"));
                review.put("comment", rs.getString("comment"));
                review.put("rating", rs.getInt("rating"));
                reviews.add(review);
            }
        }
        return reviews;
    }
}
