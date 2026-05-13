<%@ page import="java.util.List" %>
<%@ page import="com.radi.demo7.model.Product" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    List<Product> products = (List<Product>) request.getAttribute("data");
    String user = (String) request.getAttribute("user");
    String token = request.getParameter("token");
    Boolean isAdmin = (Boolean) request.getAttribute("isAdmin");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Products</title>
</head>
<body>

<h1>Product List</h1>

<p>Logged in as: <strong><%= user %></strong>
<% if (Boolean.TRUE.equals(isAdmin)) { %>
    &nbsp;<span style="color:green;">[Admin]</span>
<% } %>
</p>

<% if (Boolean.TRUE.equals(isAdmin)) { %>
<a href="add-product.jsp?token=<%= token %>">Add Product</a> |
<% } %>
<a href="logout">Logout</a>

<hr>

<table border="1" cellpadding="10">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Price</th>
        <th>Details</th>
        <% if (Boolean.TRUE.equals(isAdmin)) { %><th>Delete</th><% } %>
    </tr>

    <% if (products != null) {
        for (Product p : products) { %>
    <tr>
        <td><%= p.getId() %></td>
        <td><%= p.getName() %></td>
        <td>$<%= p.getPrice() %></td>
        <td>
            <a href="product-details?id=<%= p.getId() %>&token=<%= token %>">View Details</a>
        </td>
        <% if (Boolean.TRUE.equals(isAdmin)) { %>
        <td>
            <form action="delete-product" method="post">
                <input type="hidden" name="id" value="<%= p.getId() %>">
                <input type="hidden" name="token" value="<%= token %>">
                <button type="submit">Delete</button>
            </form>
        </td>
        <% } %>
    </tr>
    <% } } %>
</table>

<hr>

<form action="delete-account" method="post">
    <input type="hidden" name="token" value="<%= token %>">
    <button type="submit" onclick="return confirm('Are you sure you want to delete your account?')">
        Delete My Account
    </button>
</form>

</body>
</html>
