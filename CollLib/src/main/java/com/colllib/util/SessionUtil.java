package com.colllib.util;

import com.colllib.model.User;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Session and cookie management utility.
 * Centralizes all session-related operations for authentication and flash messages.
 */
public class SessionUtil {

    // ─── Session Attribute Keys ──────────────────────────────
    public static final String SESSION_USER         = "loggedInUser";
    public static final String SESSION_USER_ROLE    = "userRole";
    public static final String SESSION_USER_ID      = "userId";
    public static final String FLASH_MESSAGE        = "flashMessage";
    public static final String FLASH_TYPE           = "flashType";

    // ─── Cookie Configuration ────────────────────────────────
    private static final String COOKIE_USER_EMAIL   = "colllib_user_email";
    private static final String COOKIE_REMEMBER     = "colllib_remember";
    private static final int COOKIE_MAX_AGE         = 7 * 24 * 60 * 60; // 7 days
    private static final int SESSION_TIMEOUT        = 30 * 60;           // 30 minutes

    // ─── Session Methods ─────────────────────────────────────

    /**
     * Store logged-in user in session after successful authentication.
     */
    public static void setLoggedInUser(HttpSession session, User user) {
        session.setAttribute(SESSION_USER, user);
        session.setAttribute(SESSION_USER_ROLE, user.getRole().name());
        session.setAttribute(SESSION_USER_ID, user.getUserId());
        session.setMaxInactiveInterval(SESSION_TIMEOUT);
    }

    /**
     * Get the currently logged-in user from session.
     *
     * @return User object, or null if not logged in
     */
    public static User getLoggedInUser(HttpSession session) {
        if (session == null) return null;
        return (User) session.getAttribute(SESSION_USER);
    }

    /**
     * Check if a user is currently logged in.
     */
    public static boolean isLoggedIn(HttpSession session) {
        return getLoggedInUser(session) != null;
    }

    /**
     * Check if the logged-in user is an admin.
     */
    public static boolean isAdmin(HttpSession session) {
        User user = getLoggedInUser(session);
        return user != null && user.isAdmin();
    }

    /**
     * Get the logged-in user's ID.
     */
    public static int getUserId(HttpSession session) {
        User user = getLoggedInUser(session);
        return user != null ? user.getUserId() : -1;
    }

    /**
     * Invalidate the session (logout).
     */
    public static void invalidateSession(HttpSession session) {
        if (session != null) {
            session.invalidate();
        }
    }

    // ─── Flash Messages ──────────────────────────────────────

    /**
     * Set a flash message to display on the next page load.
     *
     * @param session HttpSession
     * @param type    Message type: "success", "error", "warning", "info"
     * @param message The message text
     */
    public static void setFlashMessage(HttpSession session, String type, String message) {
        session.setAttribute(FLASH_TYPE, type);
        session.setAttribute(FLASH_MESSAGE, message);
    }

    /**
     * Get and clear the flash message (one-time display).
     *
     * @return Flash message string, or null if none
     */
    public static String getFlashMessage(HttpSession session) {
        String message = (String) session.getAttribute(FLASH_MESSAGE);
        if (message != null) {
            session.removeAttribute(FLASH_MESSAGE);
            session.removeAttribute(FLASH_TYPE);
        }
        return message;
    }

    /**
     * Get the flash message type (before clearing).
     */
    public static String getFlashType(HttpSession session) {
        return (String) session.getAttribute(FLASH_TYPE);
    }

    // ─── Cookie Methods ──────────────────────────────────────

    /**
     * Set "remember me" cookies after login.
     */
    public static void setRememberMeCookies(HttpServletResponse response, String email) {
        Cookie emailCookie = new Cookie(COOKIE_USER_EMAIL, email);
        emailCookie.setMaxAge(COOKIE_MAX_AGE);
        emailCookie.setPath("/");
        emailCookie.setHttpOnly(true);
        response.addCookie(emailCookie);

        Cookie rememberCookie = new Cookie(COOKIE_REMEMBER, "true");
        rememberCookie.setMaxAge(COOKIE_MAX_AGE);
        rememberCookie.setPath("/");
        rememberCookie.setHttpOnly(true);
        response.addCookie(rememberCookie);
    }

    /**
     * Get the remembered email from cookies.
     */
    public static String getRememberedEmail(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (COOKIE_USER_EMAIL.equals(cookie.getName())) {
                    return cookie.getValue();
                }
            }
        }
        return null;
    }

    /**
     * Check if "remember me" is active.
     */
    public static boolean isRemembered(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (COOKIE_REMEMBER.equals(cookie.getName()) && "true".equals(cookie.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Clear "remember me" cookies on logout.
     */
    public static void clearRememberMeCookies(HttpServletResponse response) {
        Cookie emailCookie = new Cookie(COOKIE_USER_EMAIL, "");
        emailCookie.setMaxAge(0);
        emailCookie.setPath("/");
        response.addCookie(emailCookie);

        Cookie rememberCookie = new Cookie(COOKIE_REMEMBER, "");
        rememberCookie.setMaxAge(0);
        rememberCookie.setPath("/");
        response.addCookie(rememberCookie);
    }
}
