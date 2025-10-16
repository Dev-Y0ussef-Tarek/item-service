<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Sign Up | Smart Store</title>
  <style>
    body {
      margin: 0;
      font-family: "Poppins", sans-serif;
      background: linear-gradient(135deg, #667eea, #764ba2);
      display: flex;
      flex-direction: column;
      align-items: center;
      justify-content: center;
      height: 100vh;
      color: white;
    }
    .container {
      background: rgba(255, 255, 255, 0.15);
      padding: 30px 40px;
      border-radius: 16px;
      backdrop-filter: blur(12px);
      width: 350px;
      text-align: center;
      box-shadow: 0 4px 30px rgba(0,0,0,0.1);
    }
    h2 {
      margin-bottom: 20px;
      font-size: 26px;
    }
    input {
      width: 100%;
      padding: 12px;
      margin: 10px 0;
      border: none;
      border-radius: 8px;
      outline: none;
    }
    button {
      width: 100%;
      padding: 12px;
      border: none;
      border-radius: 8px;
      background: #4CAF50;
      color: white;
      font-size: 16px;
      cursor: pointer;
      transition: background 0.3s;
    }
    button:hover {
      background: #43a047;
    }
    a {
      color: #fff;
      text-decoration: none;
      font-size: 14px;
    }
    .link {
      margin-top: 12px;
      display: block;
    }
    .error {
      color: #ffbaba;
      font-size: 14px;
    }
  </style>
</head>
<body>
  <div class="container">
    <h2>Sign Up</h2>
    <form action="UserController" method="post">
      <input type="hidden" name="action" value="signup">
      <input type="email" name="email" placeholder="Enter your Email" required>
      <input type="password" name="password" placeholder="Enter Password" required>
      <button type="submit">Create Account</button>
    </form>
    <%
      if (request.getAttribute("error") != null) {
        out.println("<p class='error'>" + request.getAttribute("error") + "</p>");
      }
    %>
    <a href="login.jsp" class="link">Already have an account? Login</a>
  </div>
</body>
</html>
