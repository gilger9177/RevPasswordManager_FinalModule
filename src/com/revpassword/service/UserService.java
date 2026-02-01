package com.revpassword.service;

import java.util.Scanner;

import com.revpassword.dao.SecurityQuestionDAO;
import com.revpassword.dao.SecurityQuestionDAOImpl;
import com.revpassword.dao.UserDAO;
import com.revpassword.dao.UserDAOImpl;
import com.revpassword.model.User;

public class UserService {

    private UserDAO userDAO;
    private SecurityQuestionDAO securityQuestionDAO;

    public UserService() {
        this.userDAO = new UserDAOImpl();
        this.securityQuestionDAO = new SecurityQuestionDAOImpl();
    }

    // ================= REGISTRATION =================

    public boolean registerUser(String name, String email, String password) {

        if (name == null || email == null || password == null) {
            return false;
        }

        if (userDAO.getUserByEmail(email) != null) {
            return false;
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);

        return userDAO.registerUser(user);
    }

    public boolean registerUserWithSecurity(
            String name,
            String email,
            String password,
            String question,
            String answer) {

        if (userDAO.getUserByEmail(email) != null) {
            System.out.println("❌ Email already exists.");
            return false;
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);

        boolean saved = userDAO.registerUser(user);
        if (!saved) return false;

        User savedUser = userDAO.getUserByEmail(email);
        if (savedUser == null) return false;

        return securityQuestionDAO.saveSecurityQuestion(
                savedUser.getUserId(), question, answer);
    }

    // ================= FORGOT PASSWORD =================

    public boolean resetPasswordWithSecurity(String email, Scanner scanner) {

        User user = userDAO.getUserByEmail(email);
        if (user == null) return false;

        String question =
                securityQuestionDAO.getQuestionByUserId(user.getUserId());

        if (question == null) return false;

        System.out.println("Security Question:");
        System.out.println(question);
        System.out.print("Enter your answer: ");
        String answer = scanner.nextLine();

        if (!securityQuestionDAO.verifyAnswer(user.getUserId(), answer)) {
            System.out.println("❌ Incorrect answer.");
            return false;
        }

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

    // ================= EDIT PROFILE =================

    public boolean updateFirstName(int userId, String firstName) {
        return userDAO.updateFirstName(userId, firstName);
    }

    public boolean updateLastName(int userId, String lastName) {
        return userDAO.updateLastName(userId, lastName);
    }

    public boolean updateEmail(int userId, String email) {
        return userDAO.updateEmail(userId, email);
    }

    public boolean updateSecurityQuestion(
            int userId,
            String question,
            String answer) {

        return securityQuestionDAO.updateSecurityQuestion(
                userId, question, answer);
    }

    // ================= FIND USER =================
    public User findUserByEmail(String email) {
        return userDAO.getUserByEmail(email);
    }
}
