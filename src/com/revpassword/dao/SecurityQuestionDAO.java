package com.revpassword.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.revpassword.util.DBConnection;

public class SecurityQuestionDAO {
	// 1️⃣ Save security question during registration
    public boolean saveSecurityQuestion(int userId, String question, String answer) {

        String sql =
            "INSERT INTO SECURITY_QUESTIONS " +
            "(QUESTION_ID, USER_ID, QUESTION_TEXT, ANSWER) " +
            "VALUES (QUESTION_SEQ.NEXTVAL, ?, ?, ?)";

        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setString(2, question);
            ps.setString(3, answer);

            int rows = ps.executeUpdate();
            return rows > 0;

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

    // 2️⃣ Fetch security question by USER_ID (for forgot password)
    public String getQuestionByUserId(int userId) {

        String sql =
            "SELECT QUESTION_TEXT FROM SECURITY_QUESTIONS WHERE USER_ID = ?";

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, userId);

            rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getString("QUESTION_TEXT");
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

    // 3️⃣ Verify security answer during forgot password
    public boolean verifyAnswer(int userId, String userAnswer) {

        String sql =
            "SELECT ANSWER FROM SECURITY_QUESTIONS WHERE USER_ID = ?";

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, userId);

            rs = ps.executeQuery();

            if (rs.next()) {
                String correctAnswer = rs.getString("ANSWER");
                return correctAnswer.equalsIgnoreCase(userAnswer);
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

        return false;
    }
}
