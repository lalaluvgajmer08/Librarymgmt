package com.colllib.service;

import com.colllib.dao.UserDAO;
import com.colllib.model.AcademicInfo;
import com.colllib.model.User;
import com.colllib.util.EncryptionUtil;
import com.colllib.util.ValidationUtil;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Service layer for authentication and registration logic.
 * Encapsulates business rules for user authentication.
 */
public class AuthService {

    private final UserDAO userDAO = new UserDAO();

    /**
     * Register a new user with validation.
     *
     * @return List of validation errors (empty if successful)
     */
    public List<String> register(User user, AcademicInfo academicInfo) throws SQLException {
        List<String> errors = new ArrayList<>();

        // Validate required fields
        if (!ValidationUtil.isValidName(user.getFullName())) {
            errors.add("Full name must contain only letters, spaces, hyphens, or apostrophes.");
        }
        if (!ValidationUtil.isValidEmail(user.getEmail())) {
            errors.add("Please enter a valid email address.");
        }
        if (!ValidationUtil.isValidPhone(user.getPhone())) {
            errors.add("Phone number must be 10-15 digits.");
        }

        // Check for duplicates
        if (errors.isEmpty()) {
            if (userDAO.existsByEmail(user.getEmail())) {
                errors.add("An account with this email already exists.");
            }
            if (userDAO.existsByPhone(user.getPhone())) {
                errors.add("An account with this phone number already exists.");
            }
            if (academicInfo != null && ValidationUtil.isNotEmpty(academicInfo.getStudentId())) {
                if (userDAO.existsByStudentId(academicInfo.getStudentId())) {
                    errors.add("This student ID is already registered.");
                }
            }
        }

        // If no errors, create the user
        if (errors.isEmpty()) {
            // Hash password
            String salt = EncryptionUtil.generateSalt();
            String hash = EncryptionUtil.hashPassword(user.getPasswordHash(), salt);
            // Note: passwordHash temporarily holds plaintext from form, now we hash it
            user.setPasswordSalt(salt);
            user.setPasswordHash(hash);
            user.setRole(User.Role.USER);
            user.setStatus(User.Status.PENDING);

            int userId = userDAO.createUser(user);
            if (userId > 0) {
                user.setUserId(userId);
                // Save academic info if provided
                if (academicInfo != null) {
                    academicInfo.setUserId(userId);
                    userDAO.createAcademicInfo(academicInfo);
                }
            } else {
                errors.add("Registration failed. Please try again.");
            }
        }

        return errors;
    }

    /**
     * Authenticate a user by email and password.
     *
     * @return User object if authentication succeeds, null otherwise
     */
    public User login(String email, String password) throws SQLException {
        if (ValidationUtil.isEmpty(email) || ValidationUtil.isEmpty(password)) {
            return null;
        }

        User user = userDAO.findByEmail(email);
        if (user == null) {
            return null; // User not found
        }

        // Verify password
        if (!EncryptionUtil.verifyPassword(password, user.getPasswordHash(), user.getPasswordSalt())) {
            return null; // Wrong password
        }

        // Check if approved
        if (!user.isApproved()) {
            return user; // Return user but controller should check status
        }

        // Load academic info
        user.setAcademicInfo(userDAO.findAcademicInfoByUserId(user.getUserId()));

        return user;
    }

    /**
     * Check if an email is available for registration.
     */
    public boolean isEmailAvailable(String email) throws SQLException {
        return !userDAO.existsByEmail(email);
    }

    /**
     * Check if a phone number is available for registration.
     */
    public boolean isPhoneAvailable(String phone) throws SQLException {
        return !userDAO.existsByPhone(phone);
    }
}
