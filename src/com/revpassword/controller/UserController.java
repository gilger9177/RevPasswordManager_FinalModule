package com.revpassword.controller;

import java.util.Scanner;

import com.revpassword.model.User;
import com.revpassword.service.AuthService;
import com.revpassword.service.UserService;

public class UserController {

    private AuthService authService;
    private UserService userService;

    public UserController() {
        this.authService = new AuthService();
        this.userService = new UserService();
    }

    // ================= REGISTER =================

    // Old registration (still valid if needed)
    public boolean register(String name, String email, String password) {
        return userService.registerUser(name, email, password);
    }

    // ✅ NEW: Register with security question
    public boolean registerWithSecurity(
            String name,
            String email,
            String password,
            String question,
            String answer) {

        return userService.registerUserWithSecurity(
                name, email, password, question, answer);
    }

    // ================= LOGIN =================

    public User login(String email, String password) {
        return authService.login(email, password);
    }

    public User findUserByEmail(String email) {
        return authService.findUserByEmail(email);
    }

    // ================= FORGOT PASSWORD =================

    public boolean forgotPassword(String email, Scanner scanner) {

        // Delegate full logic to service
        return userService.resetPasswordWithSecurity(email, scanner);
    }
}
