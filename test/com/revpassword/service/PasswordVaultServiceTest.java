package com.revpassword.service;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import com.revpassword.model.User;

public class PasswordVaultServiceTest {

    private PasswordVaultService vaultService;
    private UserService userService;

    private int userId;

    @Before
    public void setUp() {

        vaultService = new PasswordVaultService();
        userService = new UserService();

        // 🔹 Create a fresh test user every time
        String email = "vault_" + System.currentTimeMillis() + "@gmail.com";

        userService.registerUser(
                "Vault User",
                email,
                "vault123"
        );

        User user = userService.findUserByEmail(email);
        userId = user.getUserId();
    }

    @Test
    public void testAddNewPassword() {

        String accountName = "gmail_" + System.currentTimeMillis();

        boolean result = vaultService.addNewPassword(
                userId,
                accountName,
                "gmail123"
        );

        assertTrue(result);
    }

    @Test
    public void testDuplicateAccount() {

        String accountName = "facebook_" + System.currentTimeMillis();

        vaultService.addNewPassword(
                userId,
                accountName,
                "fb123"
        );

        boolean result = vaultService.addNewPassword(
                userId,
                accountName,
                "newpass"
        );

        assertFalse(result);
    }

    @Test
    public void testViewPassword() {

        String accountName = "twitter_" + System.currentTimeMillis();

        vaultService.addNewPassword(
                userId,
                accountName,
                "tw123"
        );

        String password = vaultService.viewPassword(
                userId,
                accountName
        );

        assertNotNull(password);
        assertEquals("tw123", password);
    }
}
