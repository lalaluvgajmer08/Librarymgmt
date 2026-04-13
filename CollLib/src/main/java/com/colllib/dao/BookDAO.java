package com.colllib.dao;

import com.colllib.model.Book;
import com.colllib.util.DatabaseUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Book entity.
 * Handles all database operations related to book management.
 */
public class BookDAO {

    // ─── CREATE ──────────────────────────────────────────────

    public int createBook(Book book) throws SQLException {
        String sql = "INSERT INTO books (title, isbn, author, publisher, published_date, " +
                     "genre_id, rack_number, total_copies, available_copies, cover_image, description) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, book.getTitle());
            stmt.setString(2, book.getIsbn());
            stmt.setString(3, book.getAuthor());
            stmt.setString(4, book.getPublisher());
            stmt.setDate(5, book.getPublishedDate() != null ?
                    new java.sql.Date(book.getPublishedDate().getTime()) : null);
            stmt.setInt(6, book.getGenreId());
            stmt.setInt(7, book.getRackNumber());
            stmt.setInt(8, book.getTotalCopies());
            stmt.setInt(9, book.getAvailableCopies());
            stmt.setString(10, book.getCoverImage());
            stmt.setString(11, book.getDescription());

            int affectedRows = stmt.executeUpdate();
            if (affectedRows > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) return rs.getInt(1);
                }
            }
        }
        return -1;
    }

    // ─── READ ────────────────────────────────────────────────

    public Book findById(int bookId) throws SQLException {
        String sql = "SELECT b.*, g.genre_name FROM books b " +
                     "LEFT JOIN genres g ON b.genre_id = g.genre_id " +
                     "WHERE b.book_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, bookId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) return mapResultSetToBook(rs);
            }
        }
        return null;
    }

    public List<Book> findAll() throws SQLException {
        String sql = "SELECT b.*, g.genre_name FROM books b " +
                     "LEFT JOIN genres g ON b.genre_id = g.genre_id " +
                     "ORDER BY b.title ASC";
        return executeBookQuery(sql);
    }

    /**
     * Paginated book listing.
     */
    public List<Book> findAll(int page, int pageSize) throws SQLException {
        String sql = "SELECT b.*, g.genre_name FROM books b " +
                     "LEFT JOIN genres g ON b.genre_id = g.genre_id " +
                     "ORDER BY b.title ASC LIMIT ? OFFSET ?";

        List<Book> books = new ArrayList<>();
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, pageSize);
            stmt.setInt(2, (page - 1) * pageSize);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    books.add(mapResultSetToBook(rs));
                }
            }
        }
        return books;
    }

    public List<Book> findByGenre(int genreId) throws SQLException {
        String sql = "SELECT b.*, g.genre_name FROM books b " +
                     "LEFT JOIN genres g ON b.genre_id = g.genre_id " +
                     "WHERE b.genre_id = ? ORDER BY b.title ASC";

        List<Book> books = new ArrayList<>();
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, genreId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    books.add(mapResultSetToBook(rs));
                }
            }
        }
        return books;
    }

    /**
     * Search books by title, author, or ISBN.
     */
    public List<Book> searchBooks(String keyword) throws SQLException {
        String sql = "SELECT b.*, g.genre_name FROM books b " +
                     "LEFT JOIN genres g ON b.genre_id = g.genre_id " +
                     "WHERE b.title LIKE ? OR b.author LIKE ? OR b.isbn LIKE ? " +
                     "ORDER BY b.title ASC";

        List<Book> books = new ArrayList<>();
        String searchTerm = "%" + keyword + "%";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, searchTerm);
            stmt.setString(2, searchTerm);
            stmt.setString(3, searchTerm);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    books.add(mapResultSetToBook(rs));
                }
            }
        }
        return books;
    }

    public int countAll() throws SQLException {
        String sql = "SELECT COUNT(*) FROM books";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        }
        return 0;
    }

    public int countAvailable() throws SQLException {
        String sql = "SELECT COUNT(*) FROM books WHERE available_copies > 0";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        }
        return 0;
    }

    // ─── UPDATE ──────────────────────────────────────────────

    public boolean updateBook(Book book) throws SQLException {
        String sql = "UPDATE books SET title = ?, isbn = ?, author = ?, publisher = ?, " +
                     "published_date = ?, genre_id = ?, rack_number = ?, total_copies = ?, " +
                     "available_copies = ?, cover_image = ?, description = ? WHERE book_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, book.getTitle());
            stmt.setString(2, book.getIsbn());
            stmt.setString(3, book.getAuthor());
            stmt.setString(4, book.getPublisher());
            stmt.setDate(5, book.getPublishedDate() != null ?
                    new java.sql.Date(book.getPublishedDate().getTime()) : null);
            stmt.setInt(6, book.getGenreId());
            stmt.setInt(7, book.getRackNumber());
            stmt.setInt(8, book.getTotalCopies());
            stmt.setInt(9, book.getAvailableCopies());
            stmt.setString(10, book.getCoverImage());
            stmt.setString(11, book.getDescription());
            stmt.setInt(12, book.getBookId());

            return stmt.executeUpdate() > 0;
        }
    }

    // ─── DELETE ──────────────────────────────────────────────

    public boolean deleteBook(int bookId) throws SQLException {
        String sql = "DELETE FROM books WHERE book_id = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, bookId);
            return stmt.executeUpdate() > 0;
        }
    }

    // ─── EXISTENCE CHECK ─────────────────────────────────────

    public boolean existsByIsbn(String isbn) throws SQLException {
        String sql = "SELECT COUNT(*) FROM books WHERE isbn = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, isbn);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        }
        return false;
    }

    public boolean existsByIsbnExcluding(String isbn, int bookId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM books WHERE isbn = ? AND book_id != ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, isbn);
            stmt.setInt(2, bookId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        }
        return false;
    }

    /**
     * Check if a book has any active (non-returned) issues.
     */
    public boolean hasActiveIssues(int bookId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM book_issues WHERE book_id = ? AND status = 'ISSUED'";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, bookId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        }
        return false;
    }

    // ─── REPORT QUERIES ──────────────────────────────────────

    /**
     * Get most issued books (by issue count).
     */
    public List<Object[]> getMostIssuedBooks(int limit) throws SQLException {
        String sql = "SELECT b.book_id, b.title, b.author, COUNT(bi.issue_id) as issue_count " +
                     "FROM books b LEFT JOIN book_issues bi ON b.book_id = bi.book_id " +
                     "GROUP BY b.book_id, b.title, b.author " +
                     "ORDER BY issue_count DESC LIMIT ?";

        List<Object[]> results = new ArrayList<>();
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, limit);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    results.add(new Object[]{
                        rs.getInt("book_id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("issue_count")
                    });
                }
            }
        }
        return results;
    }

    /**
     * Get books count per genre for reports.
     */
    public List<Object[]> getBooksPerGenre() throws SQLException {
        String sql = "SELECT g.genre_name, COUNT(b.book_id) as book_count " +
                     "FROM genres g LEFT JOIN books b ON g.genre_id = b.genre_id " +
                     "GROUP BY g.genre_id, g.genre_name ORDER BY book_count DESC";

        List<Object[]> results = new ArrayList<>();
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                results.add(new Object[]{
                    rs.getString("genre_name"),
                    rs.getInt("book_count")
                });
            }
        }
        return results;
    }

    // ─── HELPER ──────────────────────────────────────────────

    private List<Book> executeBookQuery(String sql) throws SQLException {
        List<Book> books = new ArrayList<>();
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                books.add(mapResultSetToBook(rs));
            }
        }
        return books;
    }

    private Book mapResultSetToBook(ResultSet rs) throws SQLException {
        Book book = new Book();
        book.setBookId(rs.getInt("book_id"));
        book.setTitle(rs.getString("title"));
        book.setIsbn(rs.getString("isbn"));
        book.setAuthor(rs.getString("author"));
        book.setPublisher(rs.getString("publisher"));
        book.setPublishedDate(rs.getDate("published_date"));
        book.setGenreId(rs.getInt("genre_id"));
        book.setRackNumber(rs.getInt("rack_number"));
        book.setTotalCopies(rs.getInt("total_copies"));
        book.setAvailableCopies(rs.getInt("available_copies"));
        book.setCoverImage(rs.getString("cover_image"));
        book.setDescription(rs.getString("description"));
        book.setCreatedAt(rs.getTimestamp("created_at"));
        book.setUpdatedAt(rs.getTimestamp("updated_at"));
        try {
            book.setGenreName(rs.getString("genre_name"));
        } catch (SQLException e) {
            // genre_name may not be in all queries
        }
        return book;
    }
}
