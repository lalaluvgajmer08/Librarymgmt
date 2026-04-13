package com.colllib.filter;

import com.colllib.model.User;
import com.colllib.util.SessionUtil;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/**
 * Authentication filter that protects all pages requiring login.
 * Public paths are whitelisted; all other requests require an active session.
 * Implements redirect management for unauthorized access.
 */
@WebFilter(filterName = "AuthenticationFilter", urlPatterns = {"/*"})
public class AuthenticationFilter implements Filter {

    /** Paths that don't require authentication */
    private static final List<String> PUBLIC_PATHS = Arrays.asList(
            "/",
            "/index.jsp",
            "/auth/login",
            "/auth/register",
            "/about.jsp",
            "/contact.jsp"
    );

    /** Path prefixes that don't require authentication */
    private static final List<String> PUBLIC_PREFIXES = Arrays.asList(
            "/css/",
            "/js/",
            "/images/",
            "/auth/"
    );

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("[AuthFilter] Authentication filter initialized.");
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse,
                         FilterChain chain) throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        String path = request.getRequestURI().substring(request.getContextPath().length());

        // Allow public paths
        if (isPublicPath(path)) {
            chain.doFilter(request, response);
            return;
        }

        // Check session
        HttpSession session = request.getSession(false);
        if (session == null || !SessionUtil.isLoggedIn(session)) {
            // Store requested URL for post-login redirect
            String requestedUrl = request.getRequestURI();
            if (request.getQueryString() != null) {
                requestedUrl += "?" + request.getQueryString();
            }
            if (session == null) {
                session = request.getSession(true);
            }
            session.setAttribute("redirectUrl", requestedUrl);

            response.sendRedirect(request.getContextPath() + "/auth/login");
            return;
        }

        // User is authenticated — proceed
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        System.out.println("[AuthFilter] Authentication filter destroyed.");
    }

    /**
     * Check if a path is in the public whitelist.
     */
    private boolean isPublicPath(String path) {
        // Check exact matches
        if (PUBLIC_PATHS.contains(path)) {
            return true;
        }

        // Check prefix matches
        for (String prefix : PUBLIC_PREFIXES) {
            if (path.startsWith(prefix)) {
                return true;
            }
        }

        return false;
    }
}
