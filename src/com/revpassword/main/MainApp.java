package com.revpassword.main;

import java.util.Scanner;

import com.revpassword.controller.UserController;
import com.revpassword.model.User;

public class MainApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        UserController userController = new UserController();

        boolean exit = false;

        while (!exit) {

            System.out.println("\n===== RevPassword Manager =====");
            System.out.println("[1] Create a New Account");
            System.out.println("[2] Sign in to Your Account");
            System.out.println("[3] Exit Application");
            System.out.print("Choose one option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {

                // ================= REGISTER =================
                case 1:

                    String firstName;
                    while (true) {
                        System.out.print("Enter your first name: ");
                        firstName = scanner.nextLine();
                        if (isValidName(firstName)) break;
                        System.out.println("❌ Invalid characters. Use alphabets only.");
                    }

                    String lastName;
                    while (true) {
                        System.out.print("Enter your last name: ");
                        lastName = scanner.nextLine();
                        if (isValidName(lastName)) break;
                        System.out.println("❌ Invalid characters. Use alphabets only.");
                    }

                    String fullName = firstName + " " + lastName;

                    String email;
                    while (true) {
                        System.out.print("Enter your email: ");
                        email = scanner.nextLine();
                        if (isValidGmail(email)) break;
                        System.out.println("❌ Invalid email. Only @gmail.com allowed.");
                    }

                    System.out.print("Create password: ");
                    String password = scanner.nextLine();

                    // Security question
                    System.out.println("\nSelect a security question:");
                    System.out.println("1. What is your favorite color?");
                    System.out.println("2. What is your birth city?");
                    System.out.println("3. What is your pet name?");
                    System.out.print("Choose option (1-3): ");

                    int qChoice = scanner.nextInt();
                    scanner.nextLine(); // consume newline

                    String question=null;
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
                            System.out.println("❌ Invalid option. Registration cancelled.");
                            break;
                    }

                    if (qChoice < 1 || qChoice > 3) break;

                    System.out.print("Enter your answer: ");
                    String answer = scanner.nextLine();

                    boolean registered =
                            userController.registerWithSecurity(
                                    fullName, email, password, question, answer);

                    if (registered) {
                        System.out.println("✅ Registration successful!");
                    } else {
                        System.out.println("❌ Registration failed (email may already exist).");
                    }
                    break;

                // ================= LOGIN =================
                case 2:

                    int attempts = 0;
                    final int MAX_ATTEMPTS = 5;
                    boolean loggedIn = false;

                    while (attempts < MAX_ATTEMPTS && !loggedIn) {

                        System.out.print("Enter your email: ");
                        String loginEmail = scanner.nextLine();

                        User user = userController.findUserByEmail(loginEmail);

                        if (user == null) {
                            attempts++;
                            System.out.println("❌ Email does not exist.");
                            System.out.println("Attempts left: " + (MAX_ATTEMPTS - attempts));
                            continue;
                        }

                        // password retry loop
                        while (attempts < MAX_ATTEMPTS) {

                            System.out.print("Enter your password: ");
                            String loginPassword = scanner.nextLine();

                            if (user.getPassword().equals(loginPassword)) {
                                System.out.println("✅ Login successful!");
                                System.out.println("Welcome, " + user.getName());
                                loggedIn = true;
                                break;
                            }

                            attempts++;
                            System.out.println("❌ Invalid password.");
                            System.out.println("Attempts left: " + (MAX_ATTEMPTS - attempts));
                            System.out.println("Press 9 if you forgot password");
                            System.out.println("Press any other key to retry password");

                            String option = scanner.nextLine();

                            if ("9".equals(option)) {
                                boolean reset =
                                        userController.forgotPassword(loginEmail, scanner);

                                if (reset) {
                                    System.out.println("✅ Password reset successful.");
                                } else {
                                    System.out.println("❌ Password reset failed.");
                                }
                                break;
                            }
                        }
                    }

                    if (!loggedIn && attempts == MAX_ATTEMPTS) {
                        System.out.println("\n🚫 Too many failed attempts!");
                        System.out.println(
                                "Your account has been temporarily blocked for 5 hours.");
                    }
                    break;

                // ================= EXIT =================
                case 3:
                    exit = true;
                    System.out.println("Exiting application...");
                    break;

                default:
                    System.out.println("❌ Invalid choice. Try again.");
            }
        }

        scanner.close();
    }

    // ================= VALIDATION METHODS =================

    private static boolean isValidName(String name) {
        return name != null && name.matches("[a-zA-Z]+");
    }

    private static boolean isValidGmail(String email) {
        return email != null && email.endsWith("@gmail.com");
    }
}
