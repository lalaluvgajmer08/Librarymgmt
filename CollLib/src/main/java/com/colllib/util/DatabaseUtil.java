package com.colllib.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Database utility class managing MySQL connections.
 * Uses JDBC DriverManager for connection management.
 * 
 * Configuration: Update the constants below to match your MySQL setup.
 */
public class DatabaseUtil {

    // ─── Database Configuration ──────────────────────────────
    private static final String DB_URL      = "jdbc:mysql://localhost:3306/colllib_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String DB_USER     = "root";
    private static final String DB_PASSWORD = "";   // Update with your MySQL password
    private static final String DB_DRIVER   = "com.mysql.cj.jdbc.Driver";

    // ─── Static Initializer: Load Driver ─────────────────────
    static {
        try {
            Class.forName(DB_DRIVER);
            System.out.println("[DatabaseUtil] MySQL JDBC Driver loaded successfully.");
        } catch (ClassNotFoundException e) {
            System.err.println("[DatabaseUtil] ERROR: MySQL JDBC Driver not found!");
            e.printStackTrace();
            throw new RuntimeException("Failed to load MySQL JDBC driver", e);
        }
    }

    /**
     * Get a new database connection.
     * Remember to close the connection in a finally block or try-with-resources.
     *
     * @return Connection object
     * @throws SQLException if connection fails
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    /**
     * Safely close a connection (null-safe).
     *
     * @param connection Connection to close
     */
    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                System.err.println("[DatabaseUtil] Error closing connection: " + e.getMessage());
            }
        }
    }

    /**
     * Begin a transaction (disable auto-commit).
     *
     * @param connection Connection to use
     * @throws SQLException if setting auto-commit fails
     */
    public static void beginTransaction(Connection connection) throws SQLException {
        if (connection != null) {
            connection.setAutoCommit(false);
        }
    }

    /**
     * Commit a transaction.
     *
     * @param connection Connection to commit
     * @throws SQLException if commit fails
     */
    public static void commitTransaction(Connection connection) throws SQLException {
        if (connection != null) {
            connection.commit();
            connection.setAutoCommit(true);
        }
    }

    /**
     * Rollback a transaction (null-safe, exception-safe).
     *
     * @param connection Connection to rollback
     */
    public static void rollbackTransaction(Connection connection) {
        if (connection != null) {
            try {
                connection.rollback();
                connection.setAutoCommit(true);
            } catch (SQLException e) {
                System.err.println("[DatabaseUtil] Error during rollback: " + e.getMessage());
            }
        }
    }

    /**
     * Test the database connection.
     *
     * @return true if connection is successful
     */
    public static boolean testConnection() {
        try (Connection conn = getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("[DatabaseUtil] Connection test failed: " + e.getMessage());
            return false;
        }
    }
}
