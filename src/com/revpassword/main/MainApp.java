package com.revpassword.main;

import java.util.Scanner;

import com.revpassword.controller.PasswordVaultController;
import com.revpassword.controller.UserController;
import com.revpassword.model.User;

public class MainApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        UserController userController = new UserController();
        PasswordVaultController vaultController = new PasswordVaultController();

        boolean exit = false;

        while (!exit) {

            System.out.println("\n===== RevPassword Manager =====");
            System.out.println("[1] Create a New Account");
            System.out.println("[2] Sign in to Your Account");
            System.out.println("[3] Exit Application");
            System.out.print("Choose one option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                // ================= REGISTER =================
                case 1:

                    String firstName;
                    while (true) {
                        firstName = getNonEmptyInput(scanner, "Enter your first name: ");
                        if (firstName.matches("[a-zA-Z]+")) break;
                        System.out.println("❌ Invalid first name.");
                    }

                    String lastName;
                    while (true) {
                        lastName = getNonEmptyInput(scanner, "Enter your last name: ");
                        if (lastName.matches("[a-zA-Z]+")) break;
                        System.out.println("❌ Invalid last name.");
                    }

                    String fullName = firstName + " " + lastName;

                    String email;
                    while (true) {
                        email = normalizeEmail(
                                getNonEmptyInput(scanner, "Enter your email: "));
                        if (isValidGmail(email)) break;
                        System.out.println("❌ Invalid email.");
                    }

                    String password =
                            getNonEmptyInput(scanner, "Create password: ");

                    System.out.println("\nSelect a security question:");
                    System.out.println("1. What is your favorite color?");
                    System.out.println("2. What is your birth city?");
                    System.out.println("3. What is your pet name?");
                    System.out.print("Choose option (1-3): ");

                    int qChoice = scanner.nextInt();
                    scanner.nextLine();

                    String question = null;
                    if (qChoice == 1) question = "What is your favorite color?";
                    else if (qChoice == 2) question = "What is your birth city?";
                    else if (qChoice == 3) question = "What is your pet name?";

                    if (question == null) {
                        System.out.println("❌ Registration cancelled.");
                        break;
                    }

                    String answer =
                            getNonEmptyInput(scanner, "Enter your answer: ");

                    boolean registered =
                            userController.registerWithSecurity(
                                    fullName, email, password, question, answer);

                    System.out.println(
                            registered ? "✅ Registration successful!" : "❌ Registration failed.");
                    break;

                // ================= LOGIN =================
                case 2:

                    String loginEmail =
                            getNonEmptyInput(scanner, "Enter your email: ");

                    User user =
                            userController.findUserByEmail(loginEmail);

                    if (user == null) {
                        System.out.println("❌ Email does not exist.");
                        break;
                    }

                    int attempts = 0;
                    boolean loggedIn = false;

                    while (attempts < 5 && !loggedIn) {

                        String loginPassword =
                                getNonEmptyInput(scanner, "Enter your password: ");

                        if (user.getPassword().equals(loginPassword)) {
                            System.out.println("✅ Login successful!");
                            System.out.println("Welcome, " + user.getName());
                            loggedIn = true;
                            break;
                        }

                        attempts++;
                        System.out.println("❌ Invalid password.");
                        System.out.println("Attempts left: " + (5 - attempts));
                        System.out.println("Press 9 if you forgot password");

                        if ("9".equals(scanner.nextLine())) {
                            userController.forgotPassword(loginEmail, scanner);
                            break;
                        }
                    }

                    if (!loggedIn) break;

                    // ================= INNER MENU =================
                    boolean logout = false;

                    while (!logout) {

                        System.out.println("\n===== PASSWORD VAULT =====");
                        System.out.println("1. Add New Password");
                        System.out.println("2. View All Accounts");
                        System.out.println("3. View Password");
                        System.out.println("4. Update Password");
                        System.out.println("5. Delete Account");
                        System.out.println("6. View Profile");
                        System.out.println("7. Edit Profile");
                        System.out.println("8. Logout");
                        System.out.print("Choose option: ");

                        int vaultChoice = scanner.nextInt();
                        scanner.nextLine();

                        switch (vaultChoice) {

                            case 1:
                                vaultController.addNewPassword(user, scanner);
                                break;
                            case 2:
                                vaultController.viewAllAccounts(user);
                                break;
                            case 3:
                                vaultController.viewPassword(user, scanner);
                                break;
                            case 4:
                                vaultController.updatePassword(user, scanner);
                                break;
                            case 5:
                                vaultController.deleteAccount(user, scanner);
                                break;
                            case 6:
                                userController.viewProfile(user);
                                break;
                            case 7:
                                userController.editProfile(user, scanner);
                                break;
                            case 8:
                                logout = true;
                                System.out.println("Logged out successfully.");
                                break;
                            default:
                                System.out.println("❌ Invalid option.");
                        }
                    }
                    break;

                case 3:
                    System.out.println("👋 Thank you for using RevPassword Manager!");
                    exit = true;
                    break;

                default:
                    System.out.println("❌ Invalid choice.");
            }
        }

        scanner.close();
    }

    // ================= HELPERS =================
    private static String getNonEmptyInput(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine();
            if (!input.trim().isEmpty()) return input.trim();
            System.out.println("❌ Input cannot be empty.");
        }
    }

    private static boolean isValidGmail(String email) {
        return email != null &&
                email.matches("^[a-z0-9]{2,}@(gmail|email)\\.com$");
    }

    private static String normalizeEmail(String email) {
        if (email == null) return null;
        email = email.toLowerCase();
        if (email.endsWith("@email.com")) {
            email = email.replace("@email.com", "@gmail.com");
        }
        return email;
    }
}
