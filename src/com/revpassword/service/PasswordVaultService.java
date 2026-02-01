package com.revpassword.service;

import java.util.List;
import java.util.Scanner;

import com.revpassword.dao.PasswordVaultDAO;
import com.revpassword.dao.PasswordVaultDAOImpl;
import com.revpassword.model.User;

public class PasswordVaultService {

    private PasswordVaultDAO vaultDAO;

    public PasswordVaultService() {
        this.vaultDAO = new PasswordVaultDAOImpl();
    }

    // ================= VERIFY MAIN PASSWORD =================
    private boolean verifyMainPassword(User user, Scanner scanner) {

        int attempts = 0;
        final int MAX = 5;

        while (attempts < MAX) {
            System.out.print("Re-enter main password: ");
            String input = scanner.nextLine();

            if (user.getPassword().equals(input)) {
                return true;
            }

            attempts++;
            System.out.println("❌ Wrong password. Attempts left: " + (MAX - attempts));
        }

        return false;
    }

    // ================= ADD PASSWORD =================
    public boolean addNewPassword(int userId, String account, String password) {

        if (vaultDAO.accountExists(userId, account)) {
            return false;
        }

        return vaultDAO.addPassword(userId, account, password);
    }

    public void addNewPassword(User user, Scanner scanner) {

        if (!verifyMainPassword(user, scanner)) return;

        System.out.print("Enter account name: ");
        String account = scanner.nextLine();

        System.out.print("Enter account password: ");
        String password = scanner.nextLine();

        boolean result =
                addNewPassword(user.getUserId(), account, password);

        System.out.println(result
                ? "✅ Password added"
                : "❌ Account already exists");
    }

    // ================= VIEW =================
    public List<String> viewAllAccounts(int userId) {
        return vaultDAO.getAllAccountNames(userId);
    }

    public void viewAllAccounts(User user) {

        List<String> accounts =
                vaultDAO.getAllAccountNames(user.getUserId());

        if (accounts.isEmpty()) {
            System.out.println("⚠️ No accounts found.");
            return;
        }

        for (String acc : accounts) {
            System.out.println("- " + acc);
        }
    }
    public List<String> getAllAccounts(int userId) {
        return vaultDAO.getAllAccountNames(userId);
    }

    public String viewPassword(int userId, String account) {
        return vaultDAO.getPasswordByAccount(userId, account);
    }

    // ================= UPDATE =================
    public boolean updatePassword(
            int userId,
            String account,
            String newPassword) {

        return vaultDAO.updatePassword(userId, account, newPassword);
    }

    // ================= DELETE =================
    public boolean deleteAccount(int userId, String account) {
        return vaultDAO.deleteAccount(userId, account);
    }
}
