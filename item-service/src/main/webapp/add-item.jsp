<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Add Item | Smart Store</title>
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
      background: #4CAF50;
      color: white;
      font-size: 16px;
      cursor: pointer;
      transition: 0.3s;
    }
    button:hover { background: #43a047; }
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
    <h2>Add New Item</h2>
    <form action="ItemController" method="get">
      <input type="hidden" name="action" value="add-item">
      <input type="text" name="name" placeholder="Item Name" required>
      <input type="number" step="0.01" name="price" placeholder="Price" required>
      <input type="number" name="total_number" placeholder="Total Number" required>
      <button type="submit">Add Item</button>
    </form>
    <a href="ItemController?action=show-items">⬅ Back</a>
  </div>
</body>
</html>
