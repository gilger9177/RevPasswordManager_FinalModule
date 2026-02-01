package com.revpassword.service;
import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class UserServiceTest {
	private UserService userService;

    @Before
    public void setUp() {
        userService = new UserService();
    }
    @Test
    public void testRegisterUserSuccess() {

        String email = "user_" + System.currentTimeMillis() + "@gmail.com";

        boolean result = userService.registerUser(
                "JUnit User",
                email,
                "test123"
        );

        assertTrue(result);
    }

}
