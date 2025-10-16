package com.user.service;

public interface UserService {
    boolean addUser(String email, String password) throws Exception;
    boolean checkLogin(String email, String password) throws Exception;
    boolean deleteUser(String email) throws Exception;
    boolean resetPassword(String email, String newPassword) throws Exception;
    boolean userExists(String email) throws Exception;
}
