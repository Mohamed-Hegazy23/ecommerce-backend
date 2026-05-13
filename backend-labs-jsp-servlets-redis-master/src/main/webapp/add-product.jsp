<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
  String token = request.getParameter("token");
%>
<!DOCTYPE html>
<html>
<head>
  <title>Add Product</title>
</head>
<body>

<h2>Add New Product</h2>

<%
  String error = request.getParameter("error");
  if ("empty".equals(error)) {
%>
<p style="color:red;">Product name and price are required.</p>
<%
  }
%>

<form action="add-product" method="post">
  <input type="hidden" name="token" value="<%= token %>">

  <label>Product Name:</label><br>
  <input type="text" name="name"><br><br>

  <label>Description:</label><br>
  <textarea name="description"></textarea><br><br>

  <label>Price:</label><br>
  <input type="number" step="0.01" name="price"><br><br>

  <button type="submit">Add Product</button>
</form>

<br>
<a href="ProductsMain?token=<%= token %>">Back to Products</a>

</body>
</html>