package com.revpassword.service;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import com.revpassword.model.User;

public class AuthServiceTest {

    private AuthService authService;
    private UserService userService;   // ✅ ADD THIS

    @Before
    public void setUp() {
        authService = new AuthService();
        userService = new UserService(); // ✅ INITIALIZE
    }

    @Test
    public void testLoginSuccess() {

        String email = "auth_" + System.currentTimeMillis() + "@gmail.com";
        String password = "pass123";

        // 🔹 First register the user
        userService.registerUser(
                "Auth User",
                email,
                password
        );

        // 🔹 Then login
        User user = authService.login(email, password);

        assertNotNull(user);
    }

    @Test
    public void testLoginFailure() {

        User user = authService.login(
                "nonexistinguser@gmail.com",
                "wrongpassword"
        );

        assertNull(user);
    }
}
