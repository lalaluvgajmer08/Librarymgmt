package com.colllib.dao;

import com.colllib.model.Wishlist;
import com.colllib.util.DatabaseUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Wishlist entity.
 */
public class WishlistDAO {

    public boolean addToWishlist(int userId, int bookId) throws SQLException {
        String sql = "INSERT INTO wishlists (user_id, book_id) VALUES (?, ?)";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            stmt.setInt(2, bookId);
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean removeFromWishlist(int wishlistId) throws SQLException {
        String sql = "DELETE FROM wishlists WHERE wishlist_id = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, wishlistId);
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean removeByUserAndBook(int userId, int bookId) throws SQLException {
        String sql = "DELETE FROM wishlists WHERE user_id = ? AND book_id = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            stmt.setInt(2, bookId);
            return stmt.executeUpdate() > 0;
        }
    }

    public List<Wishlist> getWishlistByUser(int userId) throws SQLException {
        String sql = "SELECT w.*, b.title as book_title, b.author as book_author, " +
                     "b.isbn as book_isbn, b.available_copies > 0 as book_available " +
                     "FROM wishlists w JOIN books b ON w.book_id = b.book_id " +
                     "WHERE w.user_id = ? ORDER BY w.added_at DESC";

        List<Wishlist> wishlists = new ArrayList<>();
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Wishlist wl = new Wishlist();
                    wl.setWishlistId(rs.getInt("wishlist_id"));
                    wl.setUserId(rs.getInt("user_id"));
                    wl.setBookId(rs.getInt("book_id"));
                    wl.setAddedAt(rs.getTimestamp("added_at"));
                    wl.setBookTitle(rs.getString("book_title"));
                    wl.setBookAuthor(rs.getString("book_author"));
                    wl.setBookIsbn(rs.getString("book_isbn"));
                    wl.setBookAvailable(rs.getBoolean("book_available"));
                    wishlists.add(wl);
                }
            }
        }
        return wishlists;
    }

    public boolean isInWishlist(int userId, int bookId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM wishlists WHERE user_id = ? AND book_id = ?";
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

    public int countByUser(int userId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM wishlists WHERE user_id = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return 0;
    }
}
