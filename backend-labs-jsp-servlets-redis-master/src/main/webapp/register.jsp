<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <title>Register</title>
</head>
<body>

<h2>Create Account</h2>

<%
  String error = request.getParameter("error");
  if ("empty".equals(error)) {
%>
<p style="color:red;">Please fill all fields.</p>
<%
} else if ("exists".equals(error)) {
%>
<p style="color:red;">Username or email already exists.</p>
<%
  }
%>

<form action="register" method="post">
  <label>Username:</label><br>
  <input type="text" name="username"><br><br>

  <label>Email:</label><br>
  <input type="email" name="email"><br><br>

  <label>Password:</label><br>
  <input type="password" name="password"><br><br>

  <button type="submit">Sign Up</button>
</form>

<br>
<a href="login.jsp">Already have an account? Login</a>

</body>
</html>