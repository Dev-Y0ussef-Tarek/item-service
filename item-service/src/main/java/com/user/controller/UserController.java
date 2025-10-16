package com.user.controller;

import java.io.IOException;
import javax.annotation.Resource;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.sql.DataSource;
import com.user.service.UserService;
import com.user.impl.UserServiceImpl;

@WebServlet("/UserController")
public class UserController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private UserService userService;

    @Resource(name = "jdbc/usersdb")
    private DataSource dataSource;

    @Override
    public void init() throws ServletException {
        userService = new UserServiceImpl(dataSource);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("forgot".equals(action)) {
            request.getRequestDispatcher("forgot.jsp").forward(request, response);
            return;
        } else if ("reset-form".equals(action)) {
            request.getRequestDispatcher("reset-password.jsp").forward(request, response);
            return;
        }
        doPost(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            switch (action) {
                case "signup":
                    signupUser(request, response);
                    break;
                case "login":
                    loginUser(request, response);
                    break;
                case "logout":
                    logoutUser(request, response);
                    break;
                case "delete-account":
                    deleteAccount(request, response);
                    break;
                case "forgot":
                    handleForgot(request, response);
                    break;
                case "reset-password":
                    resetPassword(request, response);
                    break;
                default:
                    response.sendRedirect("login.jsp");
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Something went wrong: " + e.getMessage());
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }

   
    private void handleForgot(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        String email = request.getParameter("email");

        try {
            boolean exists = userService.userExists(email);

            if (exists) {
                request.setAttribute("email", email);
                request.getRequestDispatcher("reset-password.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "Email not found");
                request.getRequestDispatcher("forgot.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error checking email");
            request.getRequestDispatcher("forgot.jsp").forward(request, response);
        }
    }

    private void resetPassword(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        String email = request.getParameter("email");
        String newPassword = request.getParameter("newPassword");
        String confirm = request.getParameter("confirmPassword");

        if (email == null || newPassword == null || confirm == null || !newPassword.equals(confirm)) {
            request.setAttribute("error", "Passwords do not match or missing fields");
            request.setAttribute("email", email);
            request.getRequestDispatcher("reset-password.jsp").forward(request, response);
            return;
        }

        try {
            boolean ok = userService.resetPassword(email, newPassword);
            if (ok) {
                request.setAttribute("message", "Password reset successful. Please login.");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "Failed to reset password");
                request.setAttribute("email", email);
                request.getRequestDispatcher("reset-password.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error resetting password");
            request.setAttribute("email", email);
            request.getRequestDispatcher("reset-password.jsp").forward(request, response);
        }
    }

    private void signupUser(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            boolean success = userService.addUser(email, password);
            if (success) {
                HttpSession session = request.getSession(true);
                session.setAttribute("email", email);
                Cookie cookie = new Cookie("email", email);
                cookie.setMaxAge(60 * 30);
                response.addCookie(cookie);
                response.sendRedirect("ItemController?action=show-items");
            } else {
                request.setAttribute("error", "Email Already Exists");
                request.getRequestDispatcher("signup.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Something went wrong, please try again.");
            request.getRequestDispatcher("signup.jsp").forward(request, response);
        }
    }

    private void loginUser(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            boolean valid = userService.checkLogin(email, password);

            if (valid) {
                HttpSession session = request.getSession(true);
                session.setAttribute("email", email);
                Cookie cookie = new Cookie("email", email);
                cookie.setMaxAge(60 * 30);
                response.addCookie(cookie);
                response.sendRedirect("ItemController?action=show-items");
            } else {
                request.setAttribute("error", "Invalid Email or Password");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Something went wrong, please try again.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }

    private void logoutUser(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }

        Cookie cookie = new Cookie("email", "");
        cookie.setMaxAge(20);
        response.addCookie(cookie);

        response.sendRedirect("login.jsp");
    }

    private void deleteAccount(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        HttpSession session = request.getSession(false);
        if (session != null) {
            String email = (String) session.getAttribute("email");
            if (email != null) {
                boolean deleted = false;
                try {
                    deleted = userService.deleteUser(email);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                session.invalidate();

                Cookie cookie = new Cookie("email", "");
                cookie.setMaxAge(20);
                response.addCookie(cookie);

                if (deleted) {
                    response.sendRedirect("signup.jsp?msg=account_deleted");
                } else {
                    response.sendRedirect("show-items.jsp?msg=delete_failed");
                }
                return;
            }
        }
        response.sendRedirect("login.jsp");
    }
}
