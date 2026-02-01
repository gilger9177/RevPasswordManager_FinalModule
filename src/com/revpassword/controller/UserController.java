package com.revpassword.controller;

import java.util.List;
import java.util.Scanner;

import com.revpassword.model.User;
import com.revpassword.service.AuthService;
import com.revpassword.service.PasswordVaultService;
import com.revpassword.service.UserService;

public class UserController {

    private AuthService authService;
    private UserService userService;
    private PasswordVaultService vaultService;   // ✅ ADD THIS

    public UserController() {
        this.authService = new AuthService();
        this.userService = new UserService();
        this.vaultService = new PasswordVaultService(); // ✅ ADD THIS
    }

    // ================= REGISTER =================

    public boolean register(String name, String email, String password) {
        return userService.registerUser(name, email, password);
    }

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
        return userService.resetPasswordWithSecurity(email, scanner);
    }

    // ================= VIEW PROFILE =================

    public void viewProfile(User user) {

        System.out.println("\n===== USER PROFILE =====");
        System.out.println("Name  : " + user.getName());
        System.out.println("Email : " + user.getEmail());

        // ✅ CORRECT SERVICE
        List<String> accounts =
                vaultService.getAllAccounts(user.getUserId());

        if (accounts.isEmpty()) {
            System.out.println("Accounts: None");
        } else {
            System.out.println("Accounts:");
            for (String acc : accounts) {
                System.out.println("- " + acc);
            }
        }
    }

    // ================= EDIT PROFILE =================

    public void editProfile(User user, Scanner scanner) {

        boolean back = false;

        while (!back) {

            System.out.println("\n===== EDIT PROFILE =====");
            System.out.println("1. Update First Name");
            System.out.println("2. Update Last Name");
            System.out.println("3. Update Email");
            System.out.println("4. Change Security Question");
            System.out.println("5. Cancel");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter new first name: ");
                    String newFirstName = scanner.nextLine();

                    if (userService.updateFirstName(user.getUserId(), newFirstName)) {
                        user.setName(newFirstName + " " +
                                user.getName().split(" ", 2)[1]);
                        System.out.println("✅ First name updated.");
                    } else {
                        System.out.println("❌ Failed to update first name.");
                    }
                    break;

                case 2:
                    System.out.print("Enter new last name: ");
                    String newLastName = scanner.nextLine();

                    if (userService.updateLastName(user.getUserId(), newLastName)) {
                        user.setName(
                                user.getName().split(" ", 2)[0]
                                + " " + newLastName);
                        System.out.println("✅ Last name updated.");
                    } else {
                        System.out.println("❌ Failed to update last name.");
                    }
                    break;

                case 3:
                    System.out.print("Enter new email: ");
                    String newEmail = scanner.nextLine();

                    if (userService.updateEmail(user.getUserId(), newEmail)) {
                        user.setEmail(newEmail);
                        System.out.println("✅ Email updated.");
                    } else {
                        System.out.println("❌ Email already exists or invalid.");
                    }
                    break;

                case 4:
                    changeSecurityQuestion(user, scanner);
                    break;

                case 5:
                    back = true;
                    break;

                default:
                    System.out.println("❌ Invalid option.");
            }
        }
    }

    // ================= CHANGE SECURITY QUESTION =================

    private void changeSecurityQuestion(User user, Scanner scanner) {

        System.out.println("\nSelect new security question:");
        System.out.println("1. What is your favorite color?");
        System.out.println("2. What is your birth city?");
        System.out.println("3. What is your pet name?");
        System.out.print("Choose option (1-3): ");

        int qChoice = scanner.nextInt();
        scanner.nextLine();

        String question = null;
        switch (qChoice) {
            case 1:
                question = "What is your favorite color?";
                break;
            case 2:
                question = "What is your birth city?";
                break;
            case 3:
                question = "What is your pet name?";
                break;
            default:
                System.out.println("❌ Invalid choice.");
                return;
        }

        System.out.print("Enter new answer: ");
        String answer = scanner.nextLine();

        if (userService.updateSecurityQuestion(
                user.getUserId(), question, answer)) {
            System.out.println("✅ Security question updated.");
        } else {
            System.out.println("❌ Failed to update security question.");
        }
    }
}
