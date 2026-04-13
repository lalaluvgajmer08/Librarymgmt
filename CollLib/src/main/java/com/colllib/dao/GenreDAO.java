package com.colllib.dao;

import com.colllib.model.Genre;
import com.colllib.util.DatabaseUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Genre entity.
 */
public class GenreDAO {

    public List<Genre> findAll() throws SQLException {
        String sql = "SELECT g.*, COUNT(b.book_id) as book_count FROM genres g " +
                     "LEFT JOIN books b ON g.genre_id = b.genre_id " +
                     "GROUP BY g.genre_id ORDER BY g.genre_name ASC";

        List<Genre> genres = new ArrayList<>();
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Genre genre = new Genre();
                genre.setGenreId(rs.getInt("genre_id"));
                genre.setGenreName(rs.getString("genre_name"));
                genre.setDescription(rs.getString("description"));
                genre.setBookCount(rs.getInt("book_count"));
                genres.add(genre);
            }
        }
        return genres;
    }

    public Genre findById(int genreId) throws SQLException {
        String sql = "SELECT * FROM genres WHERE genre_id = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, genreId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Genre genre = new Genre();
                    genre.setGenreId(rs.getInt("genre_id"));
                    genre.setGenreName(rs.getString("genre_name"));
                    genre.setDescription(rs.getString("description"));
                    return genre;
                }
            }
        }
        return null;
    }

    public int createGenre(Genre genre) throws SQLException {
        String sql = "INSERT INTO genres (genre_name, description) VALUES (?, ?)";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, genre.getGenreName());
            stmt.setString(2, genre.getDescription());
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) return rs.getInt(1);
                }
            }
        }
        return -1;
    }

    public boolean updateGenre(Genre genre) throws SQLException {
        String sql = "UPDATE genres SET genre_name = ?, description = ? WHERE genre_id = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, genre.getGenreName());
            stmt.setString(2, genre.getDescription());
            stmt.setInt(3, genre.getGenreId());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean deleteGenre(int genreId) throws SQLException {
        String sql = "DELETE FROM genres WHERE genre_id = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, genreId);
            return stmt.executeUpdate() > 0;
        }
    }
}
