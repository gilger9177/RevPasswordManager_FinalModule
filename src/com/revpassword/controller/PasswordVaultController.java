package com.revpassword.controller;

import java.util.List;
import java.util.Scanner;

import com.revpassword.model.User;
import com.revpassword.service.PasswordVaultService;

public class PasswordVaultController {

    private PasswordVaultService vaultService;

    public PasswordVaultController() {
        this.vaultService = new PasswordVaultService();
    }

    // ================= ADD NEW PASSWORD =================
    public void addNewPassword(User user, Scanner scanner) {

        if (!verifyMainPassword(user, scanner)) {
            return;
        }

        String accountName =
                getNonEmptyInput(scanner, "Enter account name: ");

        String accountPassword =
                getNonEmptyInput(scanner, "Enter password for this account: ");

        boolean added =
                vaultService.addNewPassword(
                        user.getUserId(), accountName, accountPassword);

        if (added) {
            System.out.println("✅ Password added successfully.");
        } else {
            System.out.println("❌ Account already exists or failed to add.");
        }
    }

    // ================= VIEW ALL ACCOUNTS =================
    public void viewAllAccounts(User user) {

        List<String> accounts =
                vaultService.viewAllAccounts(user.getUserId());

        if (accounts.isEmpty()) {
            System.out.println("⚠️ No accounts found.");
            return;
        }

        System.out.println("\nSaved Accounts:");
        for (String acc : accounts) {
            System.out.println("- " + acc);
        }
    }
 // ================= VIEW PASSWORD =================
    public void viewPassword(User user, Scanner scanner) {

        // 1️⃣ Get all accounts
        List<String> accounts =
                vaultService.viewAllAccounts(user.getUserId());

        // 2️⃣ If no accounts, stop immediately
        if (accounts.isEmpty()) {
            System.out.println("⚠️ No accounts found.");
            return;
        }

        // 3️⃣ Show accounts
        System.out.println("\nSaved Accounts:");
        for (String acc : accounts) {
            System.out.println("- " + acc);
        }

        // 4️⃣ Ask for account name
        String accountName =
                getNonEmptyInput(scanner, "Enter account name: ");

        // 5️⃣ Validate account existence
        if (!accounts.contains(accountName)) {
            System.out.println("❌ Account does not exist.");
            return;
        }

        // 6️⃣ Verify main password
        if (!verifyMainPassword(user, scanner)) {
            return;
        }

        // 7️⃣ Fetch and display password
        String password =
                vaultService.viewPassword(user.getUserId(), accountName);

        System.out.println("🔑 Password for " + accountName + ": " + password);
    }

    
 // ================= UPDATE PASSWORD =================
    public void updatePassword(User user, Scanner scanner) {

        // 1️⃣ Get all accounts
        List<String> accounts =
                vaultService.viewAllAccounts(user.getUserId());

        // 2️⃣ If no accounts, stop immediately
        if (accounts.isEmpty()) {
            System.out.println("⚠️ No accounts found.");
            return;
        }

        // 3️⃣ Show accounts
        System.out.println("\nSaved Accounts:");
        for (String acc : accounts) {
            System.out.println("- " + acc);
        }

        // 4️⃣ Ask for account name
        String accountName =
                getNonEmptyInput(scanner, "Enter account name to update: ");

        // 5️⃣ Validate account existence
        if (!accounts.contains(accountName)) {
            System.out.println("❌ Account does not exist.");
            return;
        }

        // 6️⃣ Verify main password
        if (!verifyMainPassword(user, scanner)) {
            return;
        }

        // 7️⃣ Ask new password
        String newPassword =
                getNonEmptyInput(scanner, "Enter new password: ");

        // 8️⃣ Update
        boolean updated =
                vaultService.updatePassword(
                        user.getUserId(), accountName, newPassword);

        if (updated) {
            System.out.println("✅ Password updated successfully.");
        } else {
            System.out.println("❌ Failed to update password.");
        }
    }
 // ================= DELETE ACCOUNT =================
    public void deleteAccount(User user, Scanner scanner) {

        // 1️⃣ Get all accounts
        List<String> accounts =
                vaultService.viewAllAccounts(user.getUserId());

        // 2️⃣ If no accounts, stop immediately
        if (accounts.isEmpty()) {
            System.out.println("⚠️ No accounts found.");
            return;
        }

        // 3️⃣ Show accounts
        System.out.println("\nSaved Accounts:");
        for (String acc : accounts) {
            System.out.println("- " + acc);
        }

        // 4️⃣ Ask for account name
        String accountName =
                getNonEmptyInput(scanner, "Enter account name to delete: ");

        // 5️⃣ Validate account existence
        if (!accounts.contains(accountName)) {
            System.out.println("❌ Account does not exist.");
            return;
        }

        // 6️⃣ Verify main password
        if (!verifyMainPassword(user, scanner)) {
            return;
        }

        // 7️⃣ Delete account
        boolean deleted =
                vaultService.deleteAccount(
                        user.getUserId(), accountName);

        if (deleted) {
            System.out.println("✅ Account deleted successfully.");
        } else {
            System.out.println("❌ Failed to delete account.");
        }
    }


    // ================= VERIFY MAIN PASSWORD =================
    private boolean verifyMainPassword(User user, Scanner scanner) {

        int attempts = 0;
        final int MAX_ATTEMPTS = 5;

        while (attempts < MAX_ATTEMPTS) {

            String inputPassword =
                    getNonEmptyInput(scanner, "enter your main password: ");

            if (user.getPassword().equals(inputPassword)) {
                return true;
            }

            attempts++;
            System.out.println(
                    "❌ Wrong password. Attempts left: "
                            + (MAX_ATTEMPTS - attempts));
        }

        System.out.println("🚫 Too many wrong attempts.");
        return false;
    }

    // ================= INPUT HELPER =================
    private String getNonEmptyInput(Scanner scanner, String message) {

        String input;

        while (true) {
            System.out.print(message);
            input = scanner.nextLine();

            if (input != null && !input.trim().isEmpty()) {
                return input.trim();
            }

            System.out.println("❌ Input cannot be empty. Please try again.");
        }
    }
}
