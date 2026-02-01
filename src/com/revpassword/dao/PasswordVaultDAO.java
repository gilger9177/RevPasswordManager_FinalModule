package com.revpassword.dao;

import java.util.List;

public interface PasswordVaultDAO {

    boolean addPassword(int userId, String accountName, String password);

    List<String> getAllAccountNames(int userId);

    String getPasswordByAccount(int userId, String accountName);

    boolean updatePassword(int userId, String accountName, String newPassword);

    boolean deleteAccount(int userId, String accountName);

    boolean accountExists(int userId, String accountName);
}
