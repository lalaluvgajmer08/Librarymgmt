package com.colllib.controller;

import com.colllib.dao.BookRequestDAO;
import com.colllib.dao.GenreDAO;
import com.colllib.dao.IssueDAO;
import com.colllib.model.User;
import com.colllib.service.BookService;
import com.colllib.service.ReportService;
import com.colllib.service.UserService;
import com.colllib.util.DateFormatterUtil;
import com.colllib.util.SessionUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Map;

/**
 * Controller for admin-only operations.
 * Manages dashboard, user approvals, book issues/returns, and reports.
 */
@WebServlet(name = "AdminController", urlPatterns = {"/admin/*"})
public class AdminController extends HttpServlet {

    private final UserService userService = new UserService();
    private final BookService bookService = new BookService();
    private final ReportService reportService = new ReportService();
    private final IssueDAO issueDAO = new IssueDAO();
    private final GenreDAO genreDAO = new GenreDAO();
    private final BookRequestDAO requestDAO = new BookRequestDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pathInfo = request.getPathInfo();
        if (pathInfo == null) pathInfo = "/dashboard";

        try {
            switch (pathInfo) {
                case "/dashboard":
                    showDashboard(request, response);
                    break;
                case "/users":
                    showUsers(request, response);
                    break;
                case "/issues":
                    showIssues(request, response);
                    break;
                case "/issue-book":
                    showIssueBookForm(request, response);
                    break;
                case "/reports":
                    showReports(request, response);
                    break;
                case "/requests":
                    showRequests(request, response);
                    break;
                default:
                    response.sendRedirect(request.getContextPath() + "/admin/dashboard");
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "An error occurred: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/views/error/500.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pathInfo = request.getPathInfo();
        if (pathInfo == null) {
            response.sendRedirect(request.getContextPath() + "/admin/dashboard");
            return;
        }

        try {
            switch (pathInfo) {
                case "/users/approve":
                    approveUser(request, response);
                    break;
                case "/users/reject":
                    rejectUser(request, response);
                    break;
                case "/users/delete":
                    deleteUser(request, response);
                    break;
                case "/issue":
                    processIssueBook(request, response);
                    break;
                case "/return":
                    processReturn(request, response);
                    break;
                case "/requests/process":
                    processRequest(request, response);
                    break;
                default:
                    response.sendRedirect(request.getContextPath() + "/admin/dashboard");
            }
        } catch (Exception e) {
            e.printStackTrace();
            SessionUtil.setFlashMessage(request.getSession(), "error", "Operation failed: " + e.getMessage());
            response.sendRedirect(request.getContextPath() + "/admin/dashboard");
        }
    }

    // ─── Dashboard ───────────────────────────────────────────

    private void showDashboard(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        Map<String, Object> stats = reportService.getDashboardStats();
        request.setAttribute("stats", stats);
        request.setAttribute("recentIssues", issueDAO.findAll());
        request.setAttribute("mostIssued", reportService.getMostIssuedBooks(5));
        request.getRequestDispatcher("/WEB-INF/views/admin/dashboard.jsp").forward(request, response);
    }

    // ─── User Management ─────────────────────────────────────

    private void showUsers(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        String filter = request.getParameter("filter");
        if ("pending".equals(filter)) {
            request.setAttribute("users", userService.getPendingApprovals());
        } else {
            request.setAttribute("users", userService.getAllUsers());
        }
        request.setAttribute("filter", filter);
        request.getRequestDispatcher("/WEB-INF/views/admin/manage-users.jsp").forward(request, response);
    }

    private void approveUser(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        int userId = Integer.parseInt(request.getParameter("userId"));
        if (userService.approveUser(userId)) {
            SessionUtil.setFlashMessage(request.getSession(), "success", "User approved successfully!");
        } else {
            SessionUtil.setFlashMessage(request.getSession(), "error", "Failed to approve user.");
        }
        response.sendRedirect(request.getContextPath() + "/admin/users?filter=pending");
    }

    private void rejectUser(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        int userId = Integer.parseInt(request.getParameter("userId"));
        if (userService.rejectUser(userId)) {
            SessionUtil.setFlashMessage(request.getSession(), "success", "User rejected.");
        } else {
            SessionUtil.setFlashMessage(request.getSession(), "error", "Failed to reject user.");
        }
        response.sendRedirect(request.getContextPath() + "/admin/users?filter=pending");
    }

    private void deleteUser(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        int userId = Integer.parseInt(request.getParameter("userId"));
        if (userService.deleteUser(userId)) {
            SessionUtil.setFlashMessage(request.getSession(), "success", "User deleted.");
        } else {
            SessionUtil.setFlashMessage(request.getSession(), "error", "Failed to delete user.");
        }
        response.sendRedirect(request.getContextPath() + "/admin/users");
    }

    // ─── Book Issues ─────────────────────────────────────────

    private void showIssues(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        request.setAttribute("issues", issueDAO.findAll());
        request.setAttribute("overdueIssues", issueDAO.findOverdue());
        request.getRequestDispatcher("/WEB-INF/views/admin/issue-book.jsp").forward(request, response);
    }

    private void showIssueBookForm(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        request.setAttribute("users", userService.getAllUsers());
        request.setAttribute("genres", genreDAO.findAll());
        request.setAttribute("issues", issueDAO.findAll());
        request.getRequestDispatcher("/WEB-INF/views/admin/issue-book.jsp").forward(request, response);
    }

    private void processIssueBook(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        int bookId = Integer.parseInt(request.getParameter("bookId"));
        int userId = Integer.parseInt(request.getParameter("userId"));
        int adminId = SessionUtil.getUserId(request.getSession());
        Date dueDate = DateFormatterUtil.parseDate(request.getParameter("dueDate"));

        String error = bookService.issueBook(bookId, userId, adminId, dueDate);
        if (error == null) {
            SessionUtil.setFlashMessage(request.getSession(), "success", "Book issued successfully!");
        } else {
            SessionUtil.setFlashMessage(request.getSession(), "error", error);
        }
        response.sendRedirect(request.getContextPath() + "/admin/issue-book");
    }

    private void processReturn(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        int issueId = Integer.parseInt(request.getParameter("issueId"));
        String error = bookService.returnBook(issueId);
        if (error == null) {
            SessionUtil.setFlashMessage(request.getSession(), "success", "Book returned successfully!");
        } else {
            SessionUtil.setFlashMessage(request.getSession(), "error", error);
        }
        response.sendRedirect(request.getContextPath() + "/admin/issue-book");
    }

    // ─── Reports ─────────────────────────────────────────────

    private void showReports(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        request.setAttribute("issueReport", reportService.getIssueVsAvailabilityReport());
        request.setAttribute("mostIssued", reportService.getMostIssuedBooks(10));
        request.setAttribute("genreDistribution", reportService.getGenreDistribution());
        request.setAttribute("overdueReport", reportService.getOverdueReport());
        request.getRequestDispatcher("/WEB-INF/views/admin/reports.jsp").forward(request, response);
    }

    // ─── Book Requests ───────────────────────────────────────

    private void showRequests(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        request.setAttribute("requests", requestDAO.findAll());
        request.setAttribute("pendingRequests", requestDAO.findPendingRequests());
        request.getRequestDispatcher("/WEB-INF/views/admin/manage-users.jsp").forward(request, response);
    }

    private void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        int requestId = Integer.parseInt(request.getParameter("requestId"));
        String status = request.getParameter("status");
        int adminId = SessionUtil.getUserId(request.getSession());

        String error = bookService.processRequest(requestId, status, adminId);
        if (error == null) {
            SessionUtil.setFlashMessage(request.getSession(), "success", "Request processed.");
        } else {
            SessionUtil.setFlashMessage(request.getSession(), "error", error);
        }
        response.sendRedirect(request.getContextPath() + "/admin/requests");
    }
}
