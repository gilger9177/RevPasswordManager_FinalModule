
RevPassword Manager
A secure, console-based Java application that allows users to
register, log in, manage profile details, and store multiple
account passwords safely using Oracle Database and JDBC.

TECHNOLOGIES USED
• Java (JDK 1.7)
• JDBC (ojdbc6.jar)
• Oracle Database 10g (Localhost)
• Eclipse IDE
• JUnit 4 (Unit Testing)
• Git & GitHub (Version Control)

APPLICATION FEATURES

1. USER REGISTRATION
• Register using:
  - First Name
  - Last Name
  - Email (@gmail.com or @email.com)
  - Password
• Email normalization:
  - @email.com is treated as @gmail.com
• Security question setup during registration:
  - Favorite color
  - Birth city
  - Pet name
• Duplicate email registration is prevented.

2. USER LOGIN
• Login using email and password.
• Password retry limit: 5 attempts.
• Forgot password option:
  - Answer security question
  - Reset password securely.
• Account temporarily blocked after multiple failures.

3. PROFILE MANAGEMENT
• View Profile:
  - Full Name
  - Email
  - All stored account names.
• Edit Profile:
  - Update first name
  - Update last name
  - Update email (validated)
  - Change security question & answer

4. PASSWORD VAULT (AFTER LOGIN)
• Add new password:
  - Verify main account password
  - Store account name + password
• View all stored accounts
• View password for a specific account (with verification)
• Update account password
• Delete account & its stored password
• Each operation validates ownership and security.

5. DATABASE STRUCTURE
Tables used:

• USERS
  - USER_ID (PK)
  - NAME
  - EMAIL
  - PASSWORD
  - CREATED_AT

• PASSWORD_VAULT
  - VAULT_ID (PK)
  - USER_ID (FK)
  - ACCOUNT_NAME
  - ACCOUNT_PASSWORD
  - CREATED_AT
  - UPDATED_AT

• SECURITY_QUESTIONS
  - QUESTION_ID (PK)
  - USER_ID (FK)
  - QUESTION_TEXT
  - ANSWER

Sequences:
• USER_SEQ
• VAULT_SEQ
• QUESTION_SEQ

6. APPLICATION ARCHITECTURE
Layered Architecture:

Main (UI)
  ↓
Controller
  ↓
Service
  ↓
DAO (Interface + Implementation)
  ↓
Oracle Database

• Controllers handle user interaction.
• Services handle business logic.
• DAO layer handles database operations.
• Models represent database entities.

7. UNIT TESTING
• JUnit 4 used for testing:
  - UserService
  - AuthService
  - PasswordVaultService
• Tests validate:
  - Registration
  - Login
  - Password storage
  - Duplicate handling

8. VERSION CONTROL
• Git used for source control.
• Project maintained in multiple modules:
  - module1: Base implementation
  - module2: Enhanced features (profile, vault, security)
• GitHub repository contains full source code.

HOW TO RUN
1. Import project into Eclipse.
2. Add ojdbc6.jar to Build Path.
3. Configure Oracle DB connection in DBConnection.java.
4. Run MainApp.java.
5. Follow console instructions.
