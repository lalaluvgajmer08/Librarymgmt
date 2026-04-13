package com.colllib.controller;

import com.colllib.dao.WishlistDAO;
import com.colllib.util.SessionUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Controller for wishlist operations.
 */
@WebServlet(name = "WishlistController", urlPatterns = {"/wishlist/*"})
public class WishlistController extends HttpServlet {

    private final WishlistDAO wishlistDAO = new WishlistDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int userId = SessionUtil.getUserId(request.getSession());
            request.setAttribute("wishlist", wishlistDAO.getWishlistByUser(userId));
            request.getRequestDispatcher("/WEB-INF/views/user/wishlist.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/user/dashboard");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pathInfo = request.getPathInfo();
        if (pathInfo == null) {
            response.sendRedirect(request.getContextPath() + "/wishlist");
            return;
        }

        try {
            int userId = SessionUtil.getUserId(request.getSession());
            int bookId = Integer.parseInt(request.getParameter("bookId"));

            switch (pathInfo) {
                case "/add":
                    if (wishlistDAO.isInWishlist(userId, bookId)) {
                        SessionUtil.setFlashMessage(request.getSession(), "info", "Book is already in your wishlist.");
                    } else {
                        wishlistDAO.addToWishlist(userId, bookId);
                        SessionUtil.setFlashMessage(request.getSession(), "success", "Added to wishlist!");
                    }
                    break;
                case "/remove":
                    wishlistDAO.removeByUserAndBook(userId, bookId);
                    SessionUtil.setFlashMessage(request.getSession(), "success", "Removed from wishlist.");
                    break;
            }

            // Redirect back to referring page or wishlist
            String referer = request.getHeader("Referer");
            if (referer != null && !referer.isEmpty()) {
                response.sendRedirect(referer);
            } else {
                response.sendRedirect(request.getContextPath() + "/wishlist");
            }

        } catch (Exception e) {
            e.printStackTrace();
            SessionUtil.setFlashMessage(request.getSession(), "error", "Wishlist operation failed.");
            response.sendRedirect(request.getContextPath() + "/wishlist");
        }
    }
}
