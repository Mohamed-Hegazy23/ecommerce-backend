package com.radi.demo7.service;

import com.radi.demo7.dao.ProductDao;
import com.radi.demo7.model.Product;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import redis.clients.jedis.Jedis;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ProductService {

    // =========================
    // Get Products (Cache + Rate Limit)
    // =========================
    public static List<Product> getProductList(String user) throws Exception {
        try (Jedis jedis = new Jedis("localhost", 6379)) {

            // Rate Limiting
            String rateKey = "rate:" + user;
            String value = jedis.get(rateKey);
            int count = (value != null) ? Integer.parseInt(value) : 0;

            if (count >= 5) {
                throw new RuntimeException("Too many requests. Please try again later.");
            }
            jedis.incr(rateKey);
            jedis.expire(rateKey, 10);

            // Redis Cache
            Gson gson = new Gson();
            String cached = jedis.get("products");
            if (cached != null) {
                System.out.println(">>> FROM REDIS CACHE");
                Type type = new TypeToken<ArrayList<Product>>() {}.getType();
                return gson.fromJson(cached, type);
            }

            // Fetch from DB via DAO
            List<Product> products = ProductDao.getAllProducts();

            // Save in Redis for 60 seconds
            jedis.setex("products", 60, gson.toJson(products));
            return products;
        }
    }

    // =========================
    // Add Product + Clear Cache
    // =========================
    public static void addProduct(String name, String description, float price) throws Exception {
        ProductDao.addProduct(name, description, price);
        clearCache();
    }

    // =========================
    // Delete Product + Clear Cache
    // =========================
    public static void deleteProduct(int productId) throws Exception {
        ProductDao.deleteProduct(productId);
        clearCache();
    }

    // =========================
    // Clear Redis Cache
    // =========================
    private static void clearCache() {
        try (Jedis jedis = new Jedis("localhost", 6379)) {
            jedis.del("products");
        }
    }

    // =========================
    // Delegate to DAO
    // =========================
    public static boolean validateUser(String username, String password) throws Exception {
        return ProductDao.validateUser(username, password);
    }

    public static boolean registerUser(String username, String email, String password) throws Exception {
        return ProductDao.registerUser(username, email, password);
    }

    public static void deleteUser(String username) throws Exception {
        ProductDao.deleteUser(username);
    }

    public static boolean isAdmin(String username) throws Exception {
        return ProductDao.isAdmin(username);
    }

    public static Product getProductById(int id) throws Exception {
        return ProductDao.getProductById(id);
    }

    public static void addReview(String username, int productId, String comment, int rating) throws Exception {
        ProductDao.addReview(username, productId, comment, rating);
    }

    public static List<Map<String, Object>> getReviewsByProductId(int productId) throws Exception {
        return ProductDao.getReviewsByProductId(productId);
    }
}
