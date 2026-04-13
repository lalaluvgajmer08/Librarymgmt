package com.colllib.dao;

import com.colllib.model.BookIssue;
import com.colllib.util.DatabaseUtil;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for BookIssue entity.
 * Handles book issuance and return tracking.
 */
public class IssueDAO {

    public int createIssue(BookIssue issue) throws SQLException {
        String sql = "INSERT INTO book_issues (book_id, user_id, issued_by, issue_date, due_date, status) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, issue.getBookId());
            stmt.setInt(2, issue.getUserId());
            stmt.setInt(3, issue.getIssuedBy());
            stmt.setDate(4, new java.sql.Date(issue.getIssueDate().getTime()));
            stmt.setDate(5, new java.sql.Date(issue.getDueDate().getTime()));
            stmt.setString(6, issue.getStatus().name());

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) return rs.getInt(1);
                }
            }
        }
        return -1;
    }

    /**
     * Process a book return.
     */
    public boolean returnBook(int issueId, BigDecimal fineAmount) throws SQLException {
        String sql = "UPDATE book_issues SET status = 'RETURNED', return_date = CURDATE(), " +
                     "fine_amount = ? WHERE issue_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setBigDecimal(1, fineAmount);
            stmt.setInt(2, issueId);
            return stmt.executeUpdate() > 0;
        }
    }

    public BookIssue findById(int issueId) throws SQLException {
        String sql = "SELECT bi.*, b.title as book_title, u.full_name as user_name, " +
                     "a.full_name as issued_by_name FROM book_issues bi " +
                     "JOIN books b ON bi.book_id = b.book_id " +
                     "JOIN users u ON bi.user_id = u.user_id " +
                     "JOIN users a ON bi.issued_by = a.user_id " +
                     "WHERE bi.issue_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, issueId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) return mapResultSetToIssue(rs);
            }
        }
        return null;
    }

    /**
     * Get all issues (admin view).
     */
    public List<BookIssue> findAll() throws SQLException {
        String sql = "SELECT bi.*, b.title as book_title, u.full_name as user_name, " +
                     "a.full_name as issued_by_name FROM book_issues bi " +
                     "JOIN books b ON bi.book_id = b.book_id " +
                     "JOIN users u ON bi.user_id = u.user_id " +
                     "JOIN users a ON bi.issued_by = a.user_id " +
                     "ORDER BY bi.created_at DESC";

        return executeIssueQuery(sql);
    }

    /**
     * Get issues by user (user's borrowed books).
     */
    public List<BookIssue> findByUser(int userId) throws SQLException {
        String sql = "SELECT bi.*, b.title as book_title, u.full_name as user_name, " +
                     "a.full_name as issued_by_name FROM book_issues bi " +
                     "JOIN books b ON bi.book_id = b.book_id " +
                     "JOIN users u ON bi.user_id = u.user_id " +
                     "JOIN users a ON bi.issued_by = a.user_id " +
                     "WHERE bi.user_id = ? ORDER BY bi.created_at DESC";

        List<BookIssue> issues = new ArrayList<>();
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    issues.add(mapResultSetToIssue(rs));
                }
            }
        }
        return issues;
    }

    /**
     * Get active (non-returned) issues for a user.
     */
    public List<BookIssue> findActiveByUser(int userId) throws SQLException {
        String sql = "SELECT bi.*, b.title as book_title, u.full_name as user_name, " +
                     "a.full_name as issued_by_name FROM book_issues bi " +
                     "JOIN books b ON bi.book_id = b.book_id " +
                     "JOIN users u ON bi.user_id = u.user_id " +
                     "JOIN users a ON bi.issued_by = a.user_id " +
                     "WHERE bi.user_id = ? AND bi.status = 'ISSUED' ORDER BY bi.due_date ASC";

        List<BookIssue> issues = new ArrayList<>();
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    issues.add(mapResultSetToIssue(rs));
                }
            }
        }
        return issues;
    }

    /**
     * Get overdue issues.
     */
    public List<BookIssue> findOverdue() throws SQLException {
        String sql = "SELECT bi.*, b.title as book_title, u.full_name as user_name, " +
                     "a.full_name as issued_by_name FROM book_issues bi " +
                     "JOIN books b ON bi.book_id = b.book_id " +
                     "JOIN users u ON bi.user_id = u.user_id " +
                     "JOIN users a ON bi.issued_by = a.user_id " +
                     "WHERE bi.status = 'ISSUED' AND bi.due_date < CURDATE() " +
                     "ORDER BY bi.due_date ASC";

        return executeIssueQuery(sql);
    }

    /**
     * Count active issues.
     */
    public int countActiveIssues() throws SQLException {
        String sql = "SELECT COUNT(*) FROM book_issues WHERE status = 'ISSUED'";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        }
        return 0;
    }

    /**
     * Count overdue issues.
     */
    public int countOverdue() throws SQLException {
        String sql = "SELECT COUNT(*) FROM book_issues WHERE status = 'ISSUED' AND due_date < CURDATE()";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        }
        return 0;
    }

    /**
     * Count books issued to a user.
     */
    public int countActiveByUser(int userId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM book_issues WHERE user_id = ? AND status = 'ISSUED'";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return 0;
    }

    // ─── HELPERS ─────────────────────────────────────────────

    private List<BookIssue> executeIssueQuery(String sql) throws SQLException {
        List<BookIssue> issues = new ArrayList<>();
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                issues.add(mapResultSetToIssue(rs));
            }
        }
        return issues;
    }

    private BookIssue mapResultSetToIssue(ResultSet rs) throws SQLException {
        BookIssue issue = new BookIssue();
        issue.setIssueId(rs.getInt("issue_id"));
        issue.setBookId(rs.getInt("book_id"));
        issue.setUserId(rs.getInt("user_id"));
        issue.setIssuedBy(rs.getInt("issued_by"));
        issue.setIssueDate(rs.getDate("issue_date"));
        issue.setDueDate(rs.getDate("due_date"));
        issue.setReturnDate(rs.getDate("return_date"));
        issue.setStatus(BookIssue.IssueStatus.valueOf(rs.getString("status")));
        issue.setFineAmount(rs.getBigDecimal("fine_amount"));
        issue.setCreatedAt(rs.getTimestamp("created_at"));
        try {
            issue.setBookTitle(rs.getString("book_title"));
            issue.setUserName(rs.getString("user_name"));
            issue.setIssuedByName(rs.getString("issued_by_name"));
        } catch (SQLException e) {
            // Transient fields may not always be present
        }
        return issue;
    }
}
