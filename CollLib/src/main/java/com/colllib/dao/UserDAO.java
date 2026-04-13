package com.colllib.dao;

import com.colllib.model.AcademicInfo;
import com.colllib.model.User;
import com.colllib.util.DatabaseUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for User entity.
 * Handles all database operations related to user management.
 */
public class UserDAO {

    // ─── CREATE ──────────────────────────────────────────────

    /**
     * Insert a new user into the database.
     *
     * @param user User object to insert
     * @return Generated user ID, or -1 if failed
     */
    public int createUser(User user) throws SQLException {
        String sql = "INSERT INTO users (full_name, email, phone, password_hash, password_salt, " +
                     "date_of_birth, address, profile_image, role, status) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, user.getFullName());
            stmt.setString(2, user.getEmail());
            stmt.setString(3, user.getPhone());
            stmt.setString(4, user.getPasswordHash());
            stmt.setString(5, user.getPasswordSalt());
            stmt.setDate(6, user.getDateOfBirth() != null ?
                    new java.sql.Date(user.getDateOfBirth().getTime()) : null);
            stmt.setString(7, user.getAddress());
            stmt.setString(8, user.getProfileImage());
            stmt.setString(9, user.getRole().name());
            stmt.setString(10, user.getStatus().name());

            int affectedRows = stmt.executeUpdate();
            if (affectedRows > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }
        }
        return -1;
    }

    /**
     * Insert academic info for a user.
     */
    public boolean createAcademicInfo(AcademicInfo info) throws SQLException {
        String sql = "INSERT INTO academic_info (user_id, student_id, course_enrolled, level, year) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, info.getUserId());
            stmt.setString(2, info.getStudentId());
            stmt.setString(3, info.getCourseEnrolled());
            stmt.setString(4, info.getLevel());
            stmt.setInt(5, info.getYear());

            return stmt.executeUpdate() > 0;
        }
    }

    // ─── READ ────────────────────────────────────────────────

    /**
     * Find a user by their ID.
     */
    public User findById(int userId) throws SQLException {
        String sql = "SELECT * FROM users WHERE user_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    User user = mapResultSetToUser(rs);
                    user.setAcademicInfo(findAcademicInfoByUserId(userId));
                    return user;
                }
            }
        }
        return null;
    }

    /**
     * Find a user by email (for login).
     */
    public User findByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM users WHERE email = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToUser(rs);
                }
            }
        }
        return null;
    }

    /**
     * Find academic info by user ID.
     */
    public AcademicInfo findAcademicInfoByUserId(int userId) throws SQLException {
        String sql = "SELECT * FROM academic_info WHERE user_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    AcademicInfo info = new AcademicInfo();
                    info.setAcademicId(rs.getInt("academic_id"));
                    info.setUserId(rs.getInt("user_id"));
                    info.setStudentId(rs.getString("student_id"));
                    info.setCourseEnrolled(rs.getString("course_enrolled"));
                    info.setLevel(rs.getString("level"));
                    info.setYear(rs.getInt("year"));
                    return info;
                }
            }
        }
        return null;
    }

    /**
     * Get all users.
     */
    public List<User> findAll() throws SQLException {
        String sql = "SELECT * FROM users ORDER BY created_at DESC";
        List<User> users = new ArrayList<>();

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                users.add(mapResultSetToUser(rs));
            }
        }
        return users;
    }

    /**
     * Get all users with a specific status.
     */
    public List<User> findByStatus(String status) throws SQLException {
        String sql = "SELECT * FROM users WHERE status = ? ORDER BY created_at DESC";
        List<User> users = new ArrayList<>();

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, status);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    users.add(mapResultSetToUser(rs));
                }
            }
        }
        return users;
    }

    /**
     * Get pending user approvals.
     */
    public List<User> findPendingApprovals() throws SQLException {
        return findByStatus("PENDING");
    }

    /**
     * Count users by role.
     */
    public int countByRole(String role) throws SQLException {
        String sql = "SELECT COUNT(*) FROM users WHERE role = ? AND status = 'APPROVED'";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, role);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return 0;
    }

    /**
     * Count pending approvals.
     */
    public int countPendingApprovals() throws SQLException {
        String sql = "SELECT COUNT(*) FROM users WHERE status = 'PENDING'";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) return rs.getInt(1);
        }
        return 0;
    }

    // ─── UPDATE ──────────────────────────────────────────────

    /**
     * Update user profile information.
     */
    public boolean updateUser(User user) throws SQLException {
        String sql = "UPDATE users SET full_name = ?, email = ?, phone = ?, " +
                     "date_of_birth = ?, address = ?, profile_image = ? WHERE user_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, user.getFullName());
            stmt.setString(2, user.getEmail());
            stmt.setString(3, user.getPhone());
            stmt.setDate(4, user.getDateOfBirth() != null ?
                    new java.sql.Date(user.getDateOfBirth().getTime()) : null);
            stmt.setString(5, user.getAddress());
            stmt.setString(6, user.getProfileImage());
            stmt.setInt(7, user.getUserId());

            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Update user password.
     */
    public boolean updatePassword(int userId, String passwordHash, String passwordSalt) throws SQLException {
        String sql = "UPDATE users SET password_hash = ?, password_salt = ? WHERE user_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, passwordHash);
            stmt.setString(2, passwordSalt);
            stmt.setInt(3, userId);

            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Update user status (approve/reject).
     */
    public boolean updateStatus(int userId, String status) throws SQLException {
        String sql = "UPDATE users SET status = ? WHERE user_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, status);
            stmt.setInt(2, userId);

            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Update academic info.
     */
    public boolean updateAcademicInfo(AcademicInfo info) throws SQLException {
        String sql = "UPDATE academic_info SET student_id = ?, course_enrolled = ?, " +
                     "level = ?, year = ? WHERE user_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, info.getStudentId());
            stmt.setString(2, info.getCourseEnrolled());
            stmt.setString(3, info.getLevel());
            stmt.setInt(4, info.getYear());
            stmt.setInt(5, info.getUserId());

            return stmt.executeUpdate() > 0;
        }
    }

    // ─── DELETE ──────────────────────────────────────────────

    /**
     * Delete a user by ID.
     */
    public boolean deleteUser(int userId) throws SQLException {
        String sql = "DELETE FROM users WHERE user_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            return stmt.executeUpdate() > 0;
        }
    }

    // ─── EXISTENCE CHECKS ────────────────────────────────────

    /**
     * Check if an email is already registered.
     */
    public boolean existsByEmail(String email) throws SQLException {
        String sql = "SELECT COUNT(*) FROM users WHERE email = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        }
        return false;
    }

    /**
     * Check if a phone number is already registered.
     */
    public boolean existsByPhone(String phone) throws SQLException {
        String sql = "SELECT COUNT(*) FROM users WHERE phone = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, phone);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        }
        return false;
    }

    /**
     * Check if a student ID is already registered.
     */
    public boolean existsByStudentId(String studentId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM academic_info WHERE student_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, studentId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        }
        return false;
    }

    // ─── HELPER METHODS ──────────────────────────────────────

    /**
     * Map a ResultSet row to a User object.
     */
    private User mapResultSetToUser(ResultSet rs) throws SQLException {
        User user = new User();
        user.setUserId(rs.getInt("user_id"));
        user.setFullName(rs.getString("full_name"));
        user.setEmail(rs.getString("email"));
        user.setPhone(rs.getString("phone"));
        user.setPasswordHash(rs.getString("password_hash"));
        user.setPasswordSalt(rs.getString("password_salt"));
        user.setDateOfBirth(rs.getDate("date_of_birth"));
        user.setAddress(rs.getString("address"));
        user.setProfileImage(rs.getString("profile_image"));
        user.setRole(User.Role.valueOf(rs.getString("role")));
        user.setStatus(User.Status.valueOf(rs.getString("status")));
        user.setCreatedAt(rs.getTimestamp("created_at"));
        user.setUpdatedAt(rs.getTimestamp("updated_at"));
        return user;
    }
}
