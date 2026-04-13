package com.colllib.service;

import com.colllib.dao.BookDAO;
import com.colllib.dao.BookRequestDAO;
import com.colllib.dao.IssueDAO;
import com.colllib.dao.UserDAO;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Service layer for generating reports and analytics.
 */
public class ReportService {

    private final BookDAO bookDAO = new BookDAO();
    private final IssueDAO issueDAO = new IssueDAO();
    private final UserDAO userDAO = new UserDAO();
    private final BookRequestDAO requestDAO = new BookRequestDAO();

    /**
     * Get admin dashboard statistics.
     */
    public Map<String, Object> getDashboardStats() throws SQLException {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalBooks", bookDAO.countAll());
        stats.put("availableBooks", bookDAO.countAvailable());
        stats.put("activeIssues", issueDAO.countActiveIssues());
        stats.put("overdueBooks", issueDAO.countOverdue());
        stats.put("totalUsers", userDAO.countByRole("USER"));
        stats.put("pendingApprovals", userDAO.countPendingApprovals());
        stats.put("pendingRequests", requestDAO.countPending());
        return stats;
    }

    /**
     * Get issue vs availability report data.
     */
    public Map<String, Object> getIssueVsAvailabilityReport() throws SQLException {
        Map<String, Object> report = new HashMap<>();
        report.put("totalBooks", bookDAO.countAll());
        report.put("availableBooks", bookDAO.countAvailable());
        report.put("activeIssues", issueDAO.countActiveIssues());
        report.put("overdueBooks", issueDAO.countOverdue());
        report.put("booksPerGenre", bookDAO.getBooksPerGenre());
        return report;
    }

    /**
     * Get most issued (favorite) books report.
     */
    public List<Object[]> getMostIssuedBooks(int limit) throws SQLException {
        return bookDAO.getMostIssuedBooks(limit);
    }

    /**
     * Get genre distribution for charts.
     */
    public List<Object[]> getGenreDistribution() throws SQLException {
        return bookDAO.getBooksPerGenre();
    }

    /**
     * Get overdue books report with user info.
     */
    public Map<String, Object> getOverdueReport() throws SQLException {
        Map<String, Object> report = new HashMap<>();
        report.put("overdueIssues", issueDAO.findOverdue());
        report.put("overdueCount", issueDAO.countOverdue());
        return report;
    }
}
