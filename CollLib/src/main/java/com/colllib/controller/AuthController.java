package com.colllib.controller;

import com.colllib.model.AcademicInfo;
import com.colllib.model.User;
import com.colllib.service.AuthService;
import com.colllib.util.DateFormatterUtil;
import com.colllib.util.SessionUtil;
import com.colllib.util.ValidationUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Controller handling authentication: login, register, logout.
 */
@WebServlet(name = "AuthController", urlPatterns = {"/auth/*"})
public class AuthController extends HttpServlet {

    private final AuthService authService = new AuthService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pathInfo = request.getPathInfo();
        if (pathInfo == null) pathInfo = "/login";

        switch (pathInfo) {
            case "/login":
                showLoginPage(request, response);
                break;
            case "/register":
                showRegisterPage(request, response);
                break;
            case "/logout":
                logout(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/auth/login");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pathInfo = request.getPathInfo();
        if (pathInfo == null) pathInfo = "/login";

        switch (pathInfo) {
            case "/login":
                processLogin(request, response);
                break;
            case "/register":
                processRegistration(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/auth/login");
        }
    }

    // ─── Login ───────────────────────────────────────────────

    private void showLoginPage(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Check if already logged in
        if (SessionUtil.isLoggedIn(request.getSession(false))) {
            User user = SessionUtil.getLoggedInUser(request.getSession());
            redirectByRole(user, request, response);
            return;
        }

        // Check for remembered email
        String rememberedEmail = SessionUtil.getRememberedEmail(request);
        if (rememberedEmail != null) {
            request.setAttribute("rememberedEmail", rememberedEmail);
        }

        request.getRequestDispatcher("/auth/login.jsp").forward(request, response);
    }

    private void processLogin(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String remember = request.getParameter("remember");

        try {
            // Validate inputs
            if (ValidationUtil.isEmpty(email) || ValidationUtil.isEmpty(password)) {
                request.setAttribute("error", "Please enter both email and password.");
                request.setAttribute("email", email);
                request.getRequestDispatcher("/auth/login.jsp").forward(request, response);
                return;
            }

            User user = authService.login(email, password);

            if (user == null) {
                request.setAttribute("error", "Invalid email or password.");
                request.setAttribute("email", email);
                request.getRequestDispatcher("/auth/login.jsp").forward(request, response);
                return;
            }

            // Check approval status
            if (user.getStatus() == User.Status.PENDING) {
                request.setAttribute("error", "Your account is pending approval. Please wait for admin approval.");
                request.setAttribute("email", email);
                request.getRequestDispatcher("/auth/login.jsp").forward(request, response);
                return;
            }

            if (user.getStatus() == User.Status.REJECTED) {
                request.setAttribute("error", "Your account has been rejected. Please contact the administrator.");
                request.setAttribute("email", email);
                request.getRequestDispatcher("/auth/login.jsp").forward(request, response);
                return;
            }

            // Successful login — set session
            SessionUtil.setLoggedInUser(request.getSession(), user);

            // Handle "remember me"
            if ("on".equals(remember)) {
                SessionUtil.setRememberMeCookies(response, email);
            }

            SessionUtil.setFlashMessage(request.getSession(), "success",
                    "Welcome back, " + user.getFullName() + "!");

            // Redirect based on role
            redirectByRole(user, request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "An unexpected error occurred. Please try again.");
            request.setAttribute("email", email);
            request.getRequestDispatcher("/auth/login.jsp").forward(request, response);
        }
    }

    // ─── Registration ────────────────────────────────────────

    private void showRegisterPage(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/auth/register.jsp").forward(request, response);
    }

    private void processRegistration(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Extract form data
        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        String dob = request.getParameter("dateOfBirth");
        String address = request.getParameter("address");
        String studentId = request.getParameter("studentId");
        String course = request.getParameter("courseEnrolled");
        String level = request.getParameter("level");
        String yearStr = request.getParameter("year");

        try {
            // Password match check
            if (!password.equals(confirmPassword)) {
                setRegistrationAttributes(request, fullName, email, phone, dob, address, studentId, course, level, yearStr);
                request.setAttribute("error", "Passwords do not match.");
                request.getRequestDispatcher("/auth/register.jsp").forward(request, response);
                return;
            }

            // Password strength check
            if (!ValidationUtil.isValidPassword(password)) {
                setRegistrationAttributes(request, fullName, email, phone, dob, address, studentId, course, level, yearStr);
                request.setAttribute("error", ValidationUtil.getPasswordRequirements());
                request.getRequestDispatcher("/auth/register.jsp").forward(request, response);
                return;
            }

            // Create User object
            User user = new User();
            user.setFullName(fullName);
            user.setEmail(email);
            user.setPhone(phone);
            user.setPasswordHash(password); // Will be hashed in service
            user.setDateOfBirth(DateFormatterUtil.parseDate(dob));
            user.setAddress(address);

            // Create AcademicInfo object
            AcademicInfo academicInfo = null;
            if (ValidationUtil.isNotEmpty(studentId)) {
                academicInfo = new AcademicInfo();
                academicInfo.setStudentId(studentId);
                academicInfo.setCourseEnrolled(course);
                academicInfo.setLevel(level);
                academicInfo.setYear(ValidationUtil.isPositiveInteger(yearStr) ? Integer.parseInt(yearStr) : 1);
            }

            // Register
            List<String> errors = authService.register(user, academicInfo);

            if (!errors.isEmpty()) {
                setRegistrationAttributes(request, fullName, email, phone, dob, address, studentId, course, level, yearStr);
                request.setAttribute("errors", errors);
                request.getRequestDispatcher("/auth/register.jsp").forward(request, response);
                return;
            }

            // Success - redirect to login with success message
            SessionUtil.setFlashMessage(request.getSession(), "success",
                    "Registration successful! Your account is pending admin approval.");
            response.sendRedirect(request.getContextPath() + "/auth/login");

        } catch (Exception e) {
            e.printStackTrace();
            setRegistrationAttributes(request, fullName, email, phone, dob, address, studentId, course, level, yearStr);
            request.setAttribute("error", "Registration failed. Please try again.");
            request.getRequestDispatcher("/auth/register.jsp").forward(request, response);
        }
    }

    // ─── Logout ──────────────────────────────────────────────

    private void logout(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        SessionUtil.clearRememberMeCookies(response);
        SessionUtil.invalidateSession(request.getSession(false));
        response.sendRedirect(request.getContextPath() + "/auth/login");
    }

    // ─── Helpers ─────────────────────────────────────────────

    private void redirectByRole(User user, HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        if (user.isAdmin()) {
            response.sendRedirect(request.getContextPath() + "/admin/dashboard");
        } else {
            response.sendRedirect(request.getContextPath() + "/user/dashboard");
        }
    }

    private void setRegistrationAttributes(HttpServletRequest request, String fullName,
            String email, String phone, String dob, String address, String studentId,
            String course, String level, String year) {
        request.setAttribute("fullName", fullName);
        request.setAttribute("email", email);
        request.setAttribute("phone", phone);
        request.setAttribute("dateOfBirth", dob);
        request.setAttribute("address", address);
        request.setAttribute("studentId", studentId);
        request.setAttribute("courseEnrolled", course);
        request.setAttribute("level", level);
        request.setAttribute("year", year);
    }
}
