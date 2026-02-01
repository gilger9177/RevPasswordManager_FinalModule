package com.revpassword.dao;

import com.revpassword.model.User;

public interface UserDAO {

    // Register
    boolean registerUser(User user);

    // Login / Fetch
    User getUserByEmail(String email);

    // Forgot password
    boolean updatePassword(String email, String newPassword);

    // Edit profile
    boolean updateFirstName(int userId, String firstName);

    boolean updateLastName(int userId, String lastName);

    boolean updateEmail(int userId, String email);
}
