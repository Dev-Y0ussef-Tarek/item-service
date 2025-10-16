<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Forgot Password</title>
  <style>
    @import url('https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600&display=swap');
    * { margin: 0; padding: 0; box-sizing: border-box; font-family: 'Poppins', sans-serif; }
    body { background: linear-gradient(135deg, #667eea, #764ba2); height: 100vh; display: flex; align-items: center; justify-content: center; }
    .container { background: #fff; width: 400px; padding: 40px; border-radius: 15px; text-align: center; box-shadow: 0 10px 30px rgba(0,0,0,0.1); }
    h2 { margin-bottom: 15px; color: #5a67d8; }
    .input-group { text-align: left; margin-bottom: 20px; }
    .input-group input { width: 100%; padding: 12px; border: 1px solid #ccc; border-radius: 8px; }
    .btn { width: 100%; background: linear-gradient(135deg, #667eea, #764ba2); color: white; border: none; padding: 12px; border-radius: 8px; cursor: pointer; }
    .btn:hover { box-shadow: 0 6px 15px rgba(102,126,234,0.4); }
    .error { color: red; font-size: 13px; margin-top: 10px; }
    .success { color: green; font-size: 13px; margin-top: 10px; }
  </style>
</head>
<body>
  <div class="container">
    <h2>Forgot Password 🔑</h2>
    <p>Enter your registered email.</p>

    <form action="UserController" method="post">
      <input type="hidden" name="action" value="forgot">
      <div class="input-group">
        <label>Email</label>
        <input type="email" name="email" required>
      </div>

      <% if (request.getAttribute("error") != null) { %>
        <div class="error"><%= request.getAttribute("error") %></div>
      <% } %>

      <% if (request.getAttribute("message") != null) { %>
        <div class="success"><%= request.getAttribute("message") %></div>
      <% } %>

      <button type="submit" class="btn">Continue</button>
    </form>
  </div>
</body>
</html>
