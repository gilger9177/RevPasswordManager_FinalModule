package com.revpassword.service;

import com.revpassword.dao.UserDAO;
import com.revpassword.dao.UserDAOImpl;
import com.revpassword.model.User;

public class AuthService {

    private UserDAO userDAO;

    public AuthService() {
        // ✅ Service depends on interface, not implementation
        this.userDAO = new UserDAOImpl();
    }

    // ================= FIND USER =================
    public User findUserByEmail(String email) {
        return userDAO.getUserByEmail(email);
    }

    // ================= PASSWORD CHECK =================
    public boolean isPasswordCorrect(User user, String password) {
        return user.getPassword().equals(password);
    }

    // ================= LOGIN =================
    public User login(String email, String password) {

        User user = userDAO.getUserByEmail(email);

        if (user == null) {
            return null;
        }

        if (user.getPassword().equals(password)) {
            return user; // ✅ login success
        }

        return null;
    }
}
