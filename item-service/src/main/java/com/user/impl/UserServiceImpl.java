package com.user.impl;

import java.sql.*;
import javax.sql.DataSource;
import com.user.service.UserService;

public class UserServiceImpl implements UserService {

    private DataSource dataSource;

    public UserServiceImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public boolean addUser(String email, String password) throws Exception {
        if (userExists(email)) return false;

        String sql = "INSERT INTO users (email, password) VALUES (?, ?)";
        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
        	preparedStatement.setString(1, email);
        	preparedStatement.setString(2, password);
            return preparedStatement.executeUpdate() > 0;
        }
    }

    @Override
    public boolean checkLogin(String email, String password) throws Exception {
        String sql = "SELECT 1 FROM users WHERE email = ? AND password = ?";
        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
        	preparedStatement.setString(1, email);
        	preparedStatement.setString(2, password);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                return resultSet.next();
            }
        }
    }

    @Override
    public boolean deleteUser(String email) throws Exception {
        String sql = "DELETE FROM users WHERE email = ?";
        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
        	preparedStatement.setString(1, email);
            return preparedStatement.executeUpdate() > 0;
        }
    }

    @Override
    public boolean resetPassword(String email, String newPassword) throws Exception {
        String sql = "UPDATE users SET password = ? WHERE email = ?";
        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
        	preparedStatement.setString(1, newPassword);
        	preparedStatement.setString(2, email);
            return preparedStatement.executeUpdate() > 0;
        }
    }

    @Override
    public boolean userExists(String email) throws Exception {
        String sql = "SELECT 1 FROM users WHERE email = ?";
        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
        	preparedStatement.setString(1, email);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                return resultSet.next();
            }
        }
    }
}
