<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <title>Login</title>
</head>
<body>

<div style="height:100vh; display:flex; justify-content:center; align-items:center; flex-direction:column;">

  <h2>Login</h2>

  <%
    String error = request.getParameter("error");
    if ("invalid".equals(error)) {
  %>
  <p style="color:red;">Invalid username or password.</p>
  <%
    }
    if ("true".equals(request.getParameter("logout"))) {
  %>
  <p style="color:green;">You have been logged out.</p>
  <%
    }
    if ("true".equals(request.getParameter("accountDeleted"))) {
  %>
  <p style="color:green;">Your account has been deleted.</p>
  <%
    }
    if ("true".equals(request.getParameter("registered"))) {
  %>
  <p style="color:green;">Account created! Please log in.</p>
  <%
    }
  %>

  <form method="post" action="login">

    <input type="text" name="username" placeholder="Username" required /><br><br>
    <input type="password" name="password" placeholder="Password" required /><br><br>

    <label>Login Method:</label><br>
    <select name="authType">
      <option value="jwt">JWT (Stateless)</option>
      <option value="session">Session (Stateful)</option>
    </select><br><br>

    <button type="submit">Login</button>

  </form>

  <br>
  <a href="register.jsp">Don't have an account? Register</a>

</div>

</body>
</html>