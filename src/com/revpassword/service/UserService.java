package com.revpassword.service;

import java.util.Scanner;

import com.revpassword.dao.SecurityQuestionDAO;
import com.revpassword.dao.UserDAO;
import com.revpassword.model.User;

public class UserService {

    private UserDAO userDAO;
    private SecurityQuestionDAO securityQuestionDAO;

    public UserService() {
        this.userDAO = new UserDAO();
        this.securityQuestionDAO = new SecurityQuestionDAO();
    }

    // ================= BASIC REGISTRATION =================

    public boolean registerUser(String name, String email, String password) {

        if (name == null || email == null || password == null) {
            return false;
        }

        User existingUser = userDAO.getUserByEmail(email);
        if (existingUser != null) {
            return false;
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);

        return userDAO.registerUser(user);
    }

    // ================= REGISTRATION WITH SECURITY QUESTION =================

    public boolean registerUserWithSecurity(
            String name,
            String email,
            String password,
            String question,
            String answer) {

        if (name == null || email == null || password == null
                || question == null || answer == null) {
            return false;
        }

        // Check duplicate email
        User existingUser = userDAO.getUserByEmail(email);
        if (existingUser != null) {
            return false;
        }

        // Save user
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);

        boolean userSaved = userDAO.registerUser(user);
        if (!userSaved) {
            return false;
        }

        // Fetch generated USER_ID
        User savedUser = userDAO.getUserByEmail(email);
        if (savedUser == null) {
            return false;
        }

        // Save security question
        return securityQuestionDAO.saveSecurityQuestion(
                savedUser.getUserId(), question, answer);
    }

    // ================= FORGOT PASSWORD =================

    public boolean resetPasswordWithSecurity(String email, Scanner scanner) {

        User user = userDAO.getUserByEmail(email);
        if (user == null) {
            return false;
        }

        // Fetch security question
        String question =
                securityQuestionDAO.getQuestionByUserId(user.getUserId());

        if (question == null) {
            System.out.println("❌ No security question found.");
            return false;
        }

        System.out.println("Security Question:");
        System.out.println(question);
        System.out.print("Enter your answer: ");
        String userAnswer = scanner.nextLine();

        boolean answerCorrect =
                securityQuestionDAO.verifyAnswer(
                        user.getUserId(), userAnswer);

        if (!answerCorrect) {
            System.out.println("❌ Incorrect answer.");
            return false;
        }

        // Reset password
        System.out.print("Enter new password: ");
        String newPassword = scanner.nextLine();

        System.out.print("Confirm new password: ");
        String confirmPassword = scanner.nextLine();

        if (!newPassword.equals(confirmPassword)) {
            System.out.println("❌ Passwords do not match.");
            return false;
        }

        return userDAO.updatePassword(email, newPassword);
    }
}
