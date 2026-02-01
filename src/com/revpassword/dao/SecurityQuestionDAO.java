package com.revpassword.dao;

public interface SecurityQuestionDAO {

    // Save during registration
    boolean saveSecurityQuestion(int userId, String question, String answer);

    // Fetch question (forgot password)
    String getQuestionByUserId(int userId);

    // Verify answer
    boolean verifyAnswer(int userId, String userAnswer);

    // Update security question (edit profile)
    boolean updateSecurityQuestion(int userId, String newQuestion, String newAnswer);

    // Check if security question exists
    boolean hasSecurityQuestion(int userId);
}
