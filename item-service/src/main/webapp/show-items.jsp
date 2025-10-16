<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.item.model.Item" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Smart Store | Items</title>
  <style>
    body {
      font-family: "Poppins", sans-serif;
      background: linear-gradient(135deg, #667eea, #764ba2);
      color: #fff;
      margin: 0;
      padding: 0;
    }
    header {
      background: rgba(255,255,255,0.1);
      display: flex;
      justify-content: space-between;
      align-items: center;
      padding: 15px 40px;
      backdrop-filter: blur(10px);
    }
    h1 {
      margin: 0;
    }
    .buttons button {
      margin-left: 10px;
      background: #e74c3c;
      color: white;
      border: none;
      border-radius: 8px;
      padding: 10px 14px;
      cursor: pointer;
      transition: 0.3s;
    }
    .buttons .logout {
      background: #4CAF50;
    }
    .buttons button:hover {
      opacity: 0.8;
    }
    table {
      margin: 40px auto;
      width: 80%;
      border-collapse: collapse;
      background: rgba(255,255,255,0.15);
      backdrop-filter: blur(8px);
      border-radius: 10px;
      overflow: hidden;
    }
    th, td {
      padding: 15px;
      text-align: center;
    }
    tr:nth-child(even) {
      background-color: rgba(255,255,255,0.05);
    }
    a.btn {
      text-decoration: none;
      background: #2196F3;
      color: white;
      padding: 6px 10px;
      border-radius: 6px;
      margin: 0 4px;
    }
    a.btn.delete {
      background: #e74c3c;
    }
    .add {
      display: block;
      margin: 20px auto;
      width: 150px;
      text-align: center;
      background: #4CAF50;
      color: white;
      padding: 10px;
      border-radius: 8px;
      text-decoration: none;
    }
  </style>
</head>
<body>
  <header>
  <h1>🛒 Smart Store</h1>
  <div class="buttons">
    <form action="UserController" method="post" style="display:inline;">
      <input type="hidden" name="action" value="logout">
      <button class="logout">Logout</button>
    </form>

    <form action="UserController" method="post" style="display:inline;">
      <input type="hidden" name="action" value="delete-account">
      <input type="hidden" name="email" value="${sessionScope.email}">
      <button onclick="return confirm('are you sure ?')">
        Delete Account
      </button>
    </form>
  </div>
</header>


  <a href="add-item.jsp" class="add">+ Add Item</a>

  <table>
    <tr>
      <th>Name</th>
      <th>Price</th>
      <th>Total Number</th>
      <th>Actions</th>
    </tr>
    <%
      List<Item> items = (List<Item>) request.getAttribute("items");
      if (items != null && !items.isEmpty()) {
        for (Item item : items) {
    %>
      <tr>
        <td><%= item.getName() %></td>
        <td><%= item.getPrice() %></td>
        <td><%= item.getTotalNumber() %></td>
        <td>
          <a class="btn" href="ItemController?action=show-item&id=<%= item.getId() %>">Update</a>
          <a class="btn delete" href="ItemController?action=delete-item&id=<%= item.getId() %>">Delete</a>
        </td>
      </tr>
    <%
        }
      } else {
    %>
      <tr><td colspan="4">No items found.</td></tr>
    <%
      }
    %>
  </table>
</body>
</html>
