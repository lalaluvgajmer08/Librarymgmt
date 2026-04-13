package com.colllib.filter;

import com.colllib.util.SessionUtil;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Authorization filter that restricts admin-only URLs.
 * Redirects non-admin users to the access-denied page.
 */
@WebFilter(filterName = "AuthorizationFilter", urlPatterns = {"/admin/*"})
public class AuthorizationFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("[AuthzFilter] Authorization filter initialized.");
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse,
                         FilterChain chain) throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        // Check if user is admin
        if (!SessionUtil.isAdmin(request.getSession(false))) {
            // Not an admin — redirect to access denied page
            response.sendRedirect(request.getContextPath() + "/WEB-INF/views/error/access-denied.jsp");
            // Alternative: forward to error page
            request.getRequestDispatcher("/WEB-INF/views/error/access-denied.jsp").forward(request, response);
            return;
        }

        // Admin user — proceed
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        System.out.println("[AuthzFilter] Authorization filter destroyed.");
    }
}
