<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String token = request.getParameter("token");
    String message = request.getParameter("message");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Error</title>
</head>
<body>

<h2>Something went wrong</h2>

<% if ("not_admin".equals(message)) { %>
<p style="color:red;">Access denied. Admin only.</p>
<% } else { %>
<p style="color:red;">An unexpected error occurred. Please try again after 10sec.</p>
<% } %>

<% if (token != null) { %>
<a href="ProductsMain?token=<%= token %>">Back to Home</a>
<% } else { %>
<a href="login.jsp">Back to Login</a>
<% } %>

</body>
</html>