<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.item.model.Item" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Update Item | Smart Store</title>
  <style>
    body {
      font-family: "Poppins", sans-serif;
      background: linear-gradient(135deg, #667eea, #764ba2);
      color: white;
      display: flex;
      flex-direction: column;
      align-items: center;
      justify-content: center;
      height: 100vh;
    }
    .container {
      background: rgba(255,255,255,0.15);
      backdrop-filter: blur(10px);
      padding: 30px;
      border-radius: 14px;
      width: 350px;
      text-align: center;
    }
    input {
      width: 100%;
      padding: 10px;
      margin: 8px 0;
      border: none;
      border-radius: 8px;
      outline: none;
    }
    button {
      width: 100%;
      padding: 12px;
      border: none;
      border-radius: 8px;
      background: #2196F3;
      color: white;
      font-size: 16px;
      cursor: pointer;
      transition: 0.3s;
    }
    button:hover { background: #1976D2; }
    a {
      color: #fff;
      text-decoration: none;
      display: block;
      margin-top: 12px;
    }
  </style>
</head>
<body>
  <div class="container">
    <h2>Update Item</h2>
    <%
      Item item = (Item) request.getAttribute("item");
    %>
    <form action="ItemController" method="get">
      <input type="hidden" name="action" value="update-item">
      <input type="hidden" name="id" value="<%= item.getId() %>">
      <input type="text" name="name" value="<%= item.getName() %>" required>
      <input type="number" step="0.01" name="price" value="<%= item.getPrice() %>" required>
      <input type="number" name="total_number" value="<%= item.getTotalNumber() %>" required>
      <button type="submit">Update</button>
    </form>
    <a href="ItemController?action=show-items">⬅ Back</a>
  </div>
</body>
</html>
