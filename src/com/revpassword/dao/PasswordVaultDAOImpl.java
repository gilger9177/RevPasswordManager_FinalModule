package com.revpassword.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.revpassword.util.DBConnection;

public class PasswordVaultDAOImpl implements PasswordVaultDAO {

    @Override
    public boolean addPassword(int userId, String accountName, String password) {

        String sql =
            "INSERT INTO PASSWORD_VAULT " +
            "(VAULT_ID, USER_ID, ACCOUNT_NAME, ACCOUNT_PASSWORD, CREATED_AT) " +
            "VALUES (VAULT_SEQ.NEXTVAL, ?, ?, ?, SYSDATE)";

        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setString(2, accountName);
            ps.setString(3, password);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;

        } finally {
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                // ignore
            }
        }
    }

    @Override
    public List<String> getAllAccountNames(int userId) {

        List<String> accounts = new ArrayList<String>();

        String sql =
            "SELECT ACCOUNT_NAME FROM PASSWORD_VAULT WHERE USER_ID = ?";

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, userId);

            rs = ps.executeQuery();
            while (rs.next()) {
                accounts.add(rs.getString("ACCOUNT_NAME"));
            }

        } catch (SQLException e) {
            e.printStackTrace();

        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                // ignore
            }
        }

        return accounts;
    }

    @Override
    public String getPasswordByAccount(int userId, String accountName) {

        String sql =
            "SELECT ACCOUNT_PASSWORD FROM PASSWORD_VAULT " +
            "WHERE USER_ID = ? AND ACCOUNT_NAME = ?";

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setString(2, accountName);

            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getString("ACCOUNT_PASSWORD");
            }

        } catch (SQLException e) {
            e.printStackTrace();

        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                // ignore
            }
        }

        return null;
    }

    @Override
    public boolean updatePassword(
            int userId,
            String accountName,
            String newPassword) {

        String sql =
            "UPDATE PASSWORD_VAULT SET ACCOUNT_PASSWORD = ? " +
            "WHERE USER_ID = ? AND ACCOUNT_NAME = ?";

        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);

            ps.setString(1, newPassword);
            ps.setInt(2, userId);
            ps.setString(3, accountName);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;

        } finally {
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                // ignore
            }
        }
    }

    @Override
    public boolean deleteAccount(int userId, String accountName) {

        String sql =
            "DELETE FROM PASSWORD_VAULT WHERE USER_ID = ? AND ACCOUNT_NAME = ?";

        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setString(2, accountName);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;

        } finally {
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                // ignore
            }
        }
    }

    @Override
    public boolean accountExists(int userId, String accountName) {

        String sql =
            "SELECT 1 FROM PASSWORD_VAULT WHERE USER_ID = ? AND ACCOUNT_NAME = ?";

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setString(2, accountName);

            rs = ps.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
            return false;

        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                // ignore
            }
        }
    }
}
