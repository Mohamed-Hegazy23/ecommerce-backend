<%@ page import="com.radi.demo7.model.Product" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    Product product = (Product) request.getAttribute("product");
    List<Map<String, Object>> reviews = (List<Map<String, Object>>) request.getAttribute("reviews");
    String token = (String) request.getAttribute("token");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Product Details</title>
</head>
<body>

<h2>Product Details</h2>

<% if (product != null) { %>

<h3><%= product.getName() %></h3>
<p><strong>Description:</strong> <%= product.getDescription() != null ? product.getDescription() : "No description available." %></p>
<p><strong>Price:</strong> $<%= product.getPrice() %></p>

<hr>

<h3>Add a Review</h3>

<form action="add-review" method="post">
    <input type="hidden" name="token" value="<%= token %>">
    <input type="hidden" name="productId" value="<%= product.getId() %>">

    <label>Rating:</label><br>
    <select name="rating">
        <option value="5">5 - Excellent</option>
        <option value="4">4 - Good</option>
        <option value="3">3 - Neutral</option>
        <option value="2">2 - Bad</option>
        <option value="1">1 - Very Bad</option>
    </select><br><br>

    <label>Comment:</label><br>
    <textarea name="comment" rows="4" cols="40"></textarea><br><br>

    <button type="submit">Submit Review</button>
</form>

<hr>

<h3>Reviews</h3>

<% if (reviews != null && !reviews.isEmpty()) {
    for (Map<String, Object> review : reviews) { %>
<div style="border:1px solid #ccc; padding:10px; margin-bottom:10px;">
    <strong>User:</strong> <%= review.get("username") %><br>
    <strong>Rating:</strong> <%= review.get("rating") %> / 5<br>
    <strong>Comment:</strong> <%= review.get("comment") %>
</div>
<% } } else { %>
<p>No reviews yet. Be the first to review!</p>
<% } %>

<% } else { %>
<p>Product not found.</p>
<% } %>

<br>
<a href="ProductsMain?token=<%= token %>">← Back to Products</a>

</body>
</html>
