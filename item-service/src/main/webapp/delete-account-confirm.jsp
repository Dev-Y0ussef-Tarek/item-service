<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Delete Account</title>
  
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/animate.css/4.1.1/animate.min.css"/>
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
  
  <style>
    body {
        background: linear-gradient(135deg, #cc2b5e, #753a88); /* Danger/Warning Gradient */
        min-height: 100vh;
        display: flex;
        justify-content: center;
        align-items: center;
        font-family: 'Inter', sans-serif;
    }
    .card-custom {
        border-radius: 15px;
        box-shadow: 0 10px 30px rgba(0, 0, 0, 0.25);
        max-width: 450px;
        width: 90%;
        background: white;
        text-align: center;
    }
    .card-header {
        background-color: #cc2b5e;
        color: white;
        border-top-left-radius: 15px;
        border-top-right-radius: 15px;
        font-size: 1.4rem;
        padding: 15px;
    }
    .btn-delete {
        background-color: #dc3545;
        border: none;
        transition: all 0.3s;
    }
    .btn-delete:hover {
        background-color: #c82333;
        box-shadow: 0 5px 15px rgba(220, 53, 69, 0.4);
        transform: translateY(-2px);
    }
    .error {
      color: #dc3545;
      background-color: #f8d7da;
      border: 1px solid #f5c2c7;
      padding: 10px;
      border-radius: 8px;
      font-size: 14px;
      margin-bottom: 15px;
    }
  </style>
</head>
<body>
  <div class="card-custom animate__animated animate__fadeInDown">
    <div class="card-header text-center">
        <i class="fas fa-exclamation-triangle"></i> Account Deletion Warning
    </div>
    <div class="card-body p-4">
        <h3 class="text-danger mb-4">Are you absolutely sure?</h3>

        <p class="text-muted">Deleting your account is a permanent action. All your data, including inventory items, will be lost immediately and cannot be recovered.</p>
        
        <!-- Error Message Display -->
        <% if (request.getAttribute("error") != null) { %>
            <div class="error"><%= request.getAttribute("error") %></div>
        <% } %>

        <form action="UserController" method="post" class="mt-4">
            <input type="hidden" name="action" value="delete-account">
            
            <button type="submit" class="btn btn-delete w-100 mb-3 text-white animate__animated animate__heartBeat animate__delay-1s">
                <i class="fas fa-trash-alt"></i> Yes, Permanently Delete My Account
            </button>
        </form>
        
        <div class="mt-3">
            <a href="ItemController?action=show-items" class="btn btn-outline-secondary btn-sm">
                <i class="fas fa-arrow-left"></i> No, Take Me Back
            </a>
        </div>
    </div>
  </div>
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
