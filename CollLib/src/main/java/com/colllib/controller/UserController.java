package com.colllib.controller;

import com.colllib.dao.IssueDAO;
import com.colllib.dao.WishlistDAO;
import com.colllib.dao.BookRequestDAO;
import com.colllib.model.User;
import com.colllib.service.BookService;
import com.colllib.service.UserService;
import com.colllib.util.DateFormatterUtil;
import com.colllib.util.SessionUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;

/**
 * Controller for user portal operations.
 * Handles dashboard, profile, my-books, and book requests.
 */
@WebServlet(name = "UserController", urlPatterns = {"/user/*"})
public class UserController extends HttpServlet {

    private final UserService userService = new UserService();
    private final BookService bookService = new BookService();
    private final IssueDAO issueDAO = new IssueDAO();
    private final WishlistDAO wishlistDAO = new WishlistDAO();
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
                case "/profile":
                    showProfile(request, response);
                    break;
                case "/my-books":
                    showMyBooks(request, response);
                    break;
                case "/my-requests":
                    showMyRequests(request, response);
                    break;
                default:
                    response.sendRedirect(request.getContextPath() + "/user/dashboard");
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/WEB-INF/views/error/500.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pathInfo = request.getPathInfo();
        if (pathInfo == null) {
            response.sendRedirect(request.getContextPath() + "/user/dashboard");
            return;
        }

        try {
            switch (pathInfo) {
                case "/profile":
                    updateProfile(request, response);
                    break;
                case "/change-password":
                    changePassword(request, response);
                    break;
                case "/request-book":
                    requestBook(request, response);
                    break;
                default:
                    response.sendRedirect(request.getContextPath() + "/user/dashboard");
            }
        } catch (Exception e) {
            e.printStackTrace();
            SessionUtil.setFlashMessage(request.getSession(), "error", "Operation failed.");
            response.sendRedirect(request.getContextPath() + "/user/dashboard");
        }
    }

    // ─── Dashboard ───────────────────────────────────────────

    private void showDashboard(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        int userId = SessionUtil.getUserId(request.getSession());
        Map<String, Object> data = userService.getUserDashboardData(userId);
        User user = SessionUtil.getLoggedInUser(request.getSession());

        request.setAttribute("dashData", data);
        request.setAttribute("user", user);
        request.setAttribute("wishlist", wishlistDAO.getWishlistByUser(userId));
        request.setAttribute("requests", requestDAO.findByUser(userId));
        request.getRequestDispatcher("/WEB-INF/views/user/dashboard.jsp").forward(request, response);
    }

    // ─── Profile ─────────────────────────────────────────────

    private void showProfile(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        int userId = SessionUtil.getUserId(request.getSession());
        User user = userService.getUserById(userId);
        request.setAttribute("user", user);
        request.getRequestDispatcher("/WEB-INF/views/user/profile.jsp").forward(request, response);
    }

    private void updateProfile(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        int userId = SessionUtil.getUserId(request.getSession());
        User user = userService.getUserById(userId);

        user.setFullName(request.getParameter("fullName"));
        user.setEmail(request.getParameter("email"));
        user.setPhone(request.getParameter("phone"));
        user.setDateOfBirth(DateFormatterUtil.parseDate(request.getParameter("dateOfBirth")));
        user.setAddress(request.getParameter("address"));

        java.util.List<String> errors = userService.updateProfile(user);
        if (errors.isEmpty()) {
            // Update session user
            User updatedUser = userService.getUserById(userId);
            SessionUtil.setLoggedInUser(request.getSession(), updatedUser);
            SessionUtil.setFlashMessage(request.getSession(), "success", "Profile updated successfully!");
        } else {
            SessionUtil.setFlashMessage(request.getSession(), "error", String.join(", ", errors));
        }
        response.sendRedirect(request.getContextPath() + "/user/profile");
    }

    private void changePassword(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        int userId = SessionUtil.getUserId(request.getSession());
        String currentPass = request.getParameter("currentPassword");
        String newPass = request.getParameter("newPassword");
        String confirmPass = request.getParameter("confirmPassword");

        if (!newPass.equals(confirmPass)) {
            SessionUtil.setFlashMessage(request.getSession(), "error", "New passwords do not match.");
            response.sendRedirect(request.getContextPath() + "/user/profile");
            return;
        }

        String error = userService.changePassword(userId, currentPass, newPass);
        if (error == null) {
            SessionUtil.setFlashMessage(request.getSession(), "success", "Password changed successfully!");
        } else {
            SessionUtil.setFlashMessage(request.getSession(), "error", error);
        }
        response.sendRedirect(request.getContextPath() + "/user/profile");
    }

    // ─── My Books ────────────────────────────────────────────

    private void showMyBooks(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        int userId = SessionUtil.getUserId(request.getSession());
        request.setAttribute("activeIssues", issueDAO.findActiveByUser(userId));
        request.setAttribute("allIssues", issueDAO.findByUser(userId));
        request.getRequestDispatcher("/WEB-INF/views/user/my-books.jsp").forward(request, response);
    }

    // ─── My Requests ─────────────────────────────────────────

    private void showMyRequests(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        int userId = SessionUtil.getUserId(request.getSession());
        request.setAttribute("requests", requestDAO.findByUser(userId));
        request.getRequestDispatcher("/WEB-INF/views/user/my-books.jsp").forward(request, response);
    }

    // ─── Request Book ────────────────────────────────────────

    private void requestBook(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        int userId = SessionUtil.getUserId(request.getSession());
        int bookId = Integer.parseInt(request.getParameter("bookId"));

        String error = bookService.requestBook(userId, bookId);
        if (error == null) {
            SessionUtil.setFlashMessage(request.getSession(), "success", "Book request submitted!");
        } else {
            SessionUtil.setFlashMessage(request.getSession(), "error", error);
        }
        response.sendRedirect(request.getContextPath() + "/books/" + bookId);
    }
}
