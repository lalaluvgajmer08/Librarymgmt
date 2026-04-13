package com.colllib.service;

import com.colllib.dao.IssueDAO;
import com.colllib.dao.UserDAO;
import com.colllib.dao.WishlistDAO;
import com.colllib.model.AcademicInfo;
import com.colllib.model.User;
import com.colllib.util.EncryptionUtil;
import com.colllib.util.ValidationUtil;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Service layer for user management.
 */
public class UserService {

    private final UserDAO userDAO = new UserDAO();
    private final IssueDAO issueDAO = new IssueDAO();
    private final WishlistDAO wishlistDAO = new WishlistDAO();

    /**
     * Approve a pending user registration.
     */
    public boolean approveUser(int userId) throws SQLException {
        return userDAO.updateStatus(userId, "APPROVED");
    }

    /**
     * Reject a pending user registration.
     */
    public boolean rejectUser(int userId) throws SQLException {
        return userDAO.updateStatus(userId, "REJECTED");
    }

    /**
     * Update user profile with validation.
     */
    public List<String> updateProfile(User user) throws SQLException {
        List<String> errors = new ArrayList<>();

        if (!ValidationUtil.isValidName(user.getFullName())) {
            errors.add("Full name must contain only letters.");
        }
        if (!ValidationUtil.isValidEmail(user.getEmail())) {
            errors.add("Invalid email format.");
        }
        if (!ValidationUtil.isValidPhone(user.getPhone())) {
            errors.add("Invalid phone number.");
        }

        if (errors.isEmpty()) {
            if (!userDAO.updateUser(user)) {
                errors.add("Failed to update profile.");
            }
        }
        return errors;
    }

    /**
     * Change user password.
     */
    public String changePassword(int userId, String currentPassword, String newPassword) throws SQLException {
        User user = userDAO.findById(userId);
        if (user == null) return "User not found.";

        // Verify current password
        if (!EncryptionUtil.verifyPassword(currentPassword, user.getPasswordHash(), user.getPasswordSalt())) {
            return "Current password is incorrect.";
        }

        // Validate new password
        if (!ValidationUtil.isValidPassword(newPassword)) {
            return ValidationUtil.getPasswordRequirements();
        }

        // Hash and save new password
        String newSalt = EncryptionUtil.generateSalt();
        String newHash = EncryptionUtil.hashPassword(newPassword, newSalt);

        if (!userDAO.updatePassword(userId, newHash, newSalt)) {
            return "Failed to update password.";
        }
        return null; // success
    }

    /**
     * Get user dashboard data (stats).
     */
    public Map<String, Object> getUserDashboardData(int userId) throws SQLException {
        Map<String, Object> data = new HashMap<>();
        data.put("activeIssues", issueDAO.countActiveByUser(userId));
        data.put("issuedBooks", issueDAO.findActiveByUser(userId));
        data.put("wishlistCount", wishlistDAO.countByUser(userId));
        return data;
    }

    /**
     * Get all users (admin).
     */
    public List<User> getAllUsers() throws SQLException {
        return userDAO.findAll();
    }

    /**
     * Get pending approvals.
     */
    public List<User> getPendingApprovals() throws SQLException {
        return userDAO.findPendingApprovals();
    }

    /**
     * Get user by ID.
     */
    public User getUserById(int userId) throws SQLException {
        return userDAO.findById(userId);
    }

    /**
     * Delete a user.
     */
    public boolean deleteUser(int userId) throws SQLException {
        return userDAO.deleteUser(userId);
    }

    /**
     * Update academic info.
     */
    public boolean updateAcademicInfo(AcademicInfo info) throws SQLException {
        return userDAO.updateAcademicInfo(info);
    }
}
