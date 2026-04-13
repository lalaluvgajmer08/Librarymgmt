package com.colllib.dao;

import com.colllib.model.BookRequest;
import com.colllib.util.DatabaseUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for BookRequest entity.
 */
public class BookRequestDAO {

    public int createRequest(BookRequest request) throws SQLException {
        String sql = "INSERT INTO book_requests (user_id, book_id, status) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, request.getUserId());
            stmt.setInt(2, request.getBookId());
            stmt.setString(3, request.getStatus().name());
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) return rs.getInt(1);
                }
            }
        }
        return -1;
    }

    public boolean processRequest(int requestId, String status, int adminId) throws SQLException {
        String sql = "UPDATE book_requests SET status = ?, processed_at = NOW(), processed_by = ? " +
                     "WHERE request_id = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setInt(2, adminId);
            stmt.setInt(3, requestId);
            return stmt.executeUpdate() > 0;
        }
    }

    public List<BookRequest> findPendingRequests() throws SQLException {
        String sql = "SELECT br.*, b.title as book_title, u.full_name as user_name " +
                     "FROM book_requests br " +
                     "JOIN books b ON br.book_id = b.book_id " +
                     "JOIN users u ON br.user_id = u.user_id " +
                     "WHERE br.status = 'PENDING' ORDER BY br.requested_at ASC";
        return executeRequestQuery(sql);
    }

    public List<BookRequest> findByUser(int userId) throws SQLException {
        String sql = "SELECT br.*, b.title as book_title, u.full_name as user_name " +
                     "FROM book_requests br " +
                     "JOIN books b ON br.book_id = b.book_id " +
                     "JOIN users u ON br.user_id = u.user_id " +
                     "WHERE br.user_id = ? ORDER BY br.requested_at DESC";

        List<BookRequest> requests = new ArrayList<>();
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) requests.add(mapResultSetToRequest(rs));
            }
        }
        return requests;
    }

    public List<BookRequest> findAll() throws SQLException {
        String sql = "SELECT br.*, b.title as book_title, u.full_name as user_name " +
                     "FROM book_requests br " +
                     "JOIN books b ON br.book_id = b.book_id " +
                     "JOIN users u ON br.user_id = u.user_id " +
                     "ORDER BY br.requested_at DESC";
        return executeRequestQuery(sql);
    }

    public int countPending() throws SQLException {
        String sql = "SELECT COUNT(*) FROM book_requests WHERE status = 'PENDING'";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        }
        return 0;
    }

    public boolean hasPendingRequest(int userId, int bookId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM book_requests WHERE user_id = ? AND book_id = ? AND status = 'PENDING'";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            stmt.setInt(2, bookId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        }
        return false;
    }

    // ─── HELPERS ─────────────────────────────────────────────

    private List<BookRequest> executeRequestQuery(String sql) throws SQLException {
        List<BookRequest> requests = new ArrayList<>();
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) requests.add(mapResultSetToRequest(rs));
        }
        return requests;
    }

    private BookRequest mapResultSetToRequest(ResultSet rs) throws SQLException {
        BookRequest req = new BookRequest();
        req.setRequestId(rs.getInt("request_id"));
        req.setUserId(rs.getInt("user_id"));
        req.setBookId(rs.getInt("book_id"));
        req.setStatus(BookRequest.RequestStatus.valueOf(rs.getString("status")));
        req.setRequestedAt(rs.getTimestamp("requested_at"));
        req.setProcessedAt(rs.getTimestamp("processed_at"));
        int processedBy = rs.getInt("processed_by");
        req.setProcessedBy(rs.wasNull() ? null : processedBy);
        try {
            req.setBookTitle(rs.getString("book_title"));
            req.setUserName(rs.getString("user_name"));
        } catch (SQLException e) { /* optional columns */ }
        return req;
    }
}
