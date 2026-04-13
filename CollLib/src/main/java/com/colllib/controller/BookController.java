package com.colllib.controller;

import com.colllib.dao.GenreDAO;
import com.colllib.model.Book;
import com.colllib.model.Genre;
import com.colllib.service.BookService;
import com.colllib.util.DateFormatterUtil;
import com.colllib.util.SessionUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Controller for book catalog operations.
 * Handles CRUD for admin and browse/search for users.
 */
@WebServlet(name = "BookController", urlPatterns = {"/books/*"})
public class BookController extends HttpServlet {

    private final BookService bookService = new BookService();
    private final GenreDAO genreDAO = new GenreDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pathInfo = request.getPathInfo();
        if (pathInfo == null) pathInfo = "/";

        try {
            if ("/search".equals(pathInfo)) {
                searchBooks(request, response);
            } else if ("/add".equals(pathInfo)) {
                showAddBookForm(request, response);
            } else if (pathInfo.startsWith("/edit/")) {
                showEditBookForm(request, response, pathInfo);
            } else if (pathInfo.startsWith("/genre/")) {
                showBooksByGenre(request, response, pathInfo);
            } else if (pathInfo.matches("/\\d+")) {
                showBookDetail(request, response, pathInfo);
            } else {
                showAllBooks(request, response);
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
            response.sendRedirect(request.getContextPath() + "/books");
            return;
        }

        try {
            switch (pathInfo) {
                case "/add":
                    processAddBook(request, response);
                    break;
                case "/edit":
                    processEditBook(request, response);
                    break;
                case "/delete":
                    processDeleteBook(request, response);
                    break;
                default:
                    response.sendRedirect(request.getContextPath() + "/books");
            }
        } catch (Exception e) {
            e.printStackTrace();
            SessionUtil.setFlashMessage(request.getSession(), "error", "Operation failed: " + e.getMessage());
            response.sendRedirect(request.getContextPath() + "/books");
        }
    }

    // ─── List All Books ──────────────────────────────────────

    private void showAllBooks(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        int page = 1;
        int pageSize = 12;
        String pageParam = request.getParameter("page");
        if (pageParam != null) {
            try { page = Integer.parseInt(pageParam); } catch (NumberFormatException e) { }
        }

        List<Book> books = bookService.getBooksPaginated(page, pageSize);
        List<Genre> genres = genreDAO.findAll();

        request.setAttribute("books", books);
        request.setAttribute("genres", genres);
        request.setAttribute("currentPage", page);
        request.setAttribute("pageSize", pageSize);
        request.getRequestDispatcher("/WEB-INF/views/admin/manage-books.jsp").forward(request, response);
    }

    // ─── Search ──────────────────────────────────────────────

    private void searchBooks(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        String query = request.getParameter("q");
        List<Book> books = bookService.searchBooks(query != null ? query : "");
        List<Genre> genres = genreDAO.findAll();

        request.setAttribute("books", books);
        request.setAttribute("genres", genres);
        request.setAttribute("searchQuery", query);
        request.getRequestDispatcher("/WEB-INF/views/user/search-results.jsp").forward(request, response);
    }

    // ─── Book By Genre ───────────────────────────────────────

    private void showBooksByGenre(HttpServletRequest request, HttpServletResponse response, String pathInfo)
            throws Exception {
        String genreIdStr = pathInfo.substring("/genre/".length());
        int genreId = Integer.parseInt(genreIdStr);

        List<Book> books = bookService.getBooksByGenre(genreId);
        List<Genre> genres = genreDAO.findAll();
        Genre currentGenre = genreDAO.findById(genreId);

        request.setAttribute("books", books);
        request.setAttribute("genres", genres);
        request.setAttribute("currentGenre", currentGenre);
        request.getRequestDispatcher("/WEB-INF/views/user/search-results.jsp").forward(request, response);
    }

    // ─── Book Detail ─────────────────────────────────────────

    private void showBookDetail(HttpServletRequest request, HttpServletResponse response, String pathInfo)
            throws Exception {
        int bookId = Integer.parseInt(pathInfo.substring(1));
        Book book = bookService.getBook(bookId);

        if (book == null) {
            response.sendRedirect(request.getContextPath() + "/books");
            return;
        }

        request.setAttribute("book", book);
        request.getRequestDispatcher("/WEB-INF/views/user/book-detail.jsp").forward(request, response);
    }

    // ─── Add Book (Admin) ────────────────────────────────────

    private void showAddBookForm(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        request.setAttribute("genres", genreDAO.findAll());
        request.getRequestDispatcher("/WEB-INF/views/admin/add-book.jsp").forward(request, response);
    }

    private void processAddBook(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        Book book = extractBookFromRequest(request);
        List<String> errors = bookService.addBook(book);

        if (!errors.isEmpty()) {
            request.setAttribute("errors", errors);
            request.setAttribute("book", book);
            request.setAttribute("genres", genreDAO.findAll());
            request.getRequestDispatcher("/WEB-INF/views/admin/add-book.jsp").forward(request, response);
            return;
        }

        SessionUtil.setFlashMessage(request.getSession(), "success", "Book added successfully!");
        response.sendRedirect(request.getContextPath() + "/books");
    }

    // ─── Edit Book (Admin) ───────────────────────────────────

    private void showEditBookForm(HttpServletRequest request, HttpServletResponse response, String pathInfo)
            throws Exception {
        int bookId = Integer.parseInt(pathInfo.substring("/edit/".length()));
        Book book = bookService.getBook(bookId);

        if (book == null) {
            response.sendRedirect(request.getContextPath() + "/books");
            return;
        }

        request.setAttribute("book", book);
        request.setAttribute("genres", genreDAO.findAll());
        request.getRequestDispatcher("/WEB-INF/views/admin/edit-book.jsp").forward(request, response);
    }

    private void processEditBook(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        Book book = extractBookFromRequest(request);
        book.setBookId(Integer.parseInt(request.getParameter("bookId")));

        List<String> errors = bookService.updateBook(book);

        if (!errors.isEmpty()) {
            request.setAttribute("errors", errors);
            request.setAttribute("book", book);
            request.setAttribute("genres", genreDAO.findAll());
            request.getRequestDispatcher("/WEB-INF/views/admin/edit-book.jsp").forward(request, response);
            return;
        }

        SessionUtil.setFlashMessage(request.getSession(), "success", "Book updated successfully!");
        response.sendRedirect(request.getContextPath() + "/books");
    }

    // ─── Delete Book (Admin) ─────────────────────────────────

    private void processDeleteBook(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        int bookId = Integer.parseInt(request.getParameter("bookId"));
        String error = bookService.deleteBook(bookId);

        if (error == null) {
            SessionUtil.setFlashMessage(request.getSession(), "success", "Book deleted successfully!");
        } else {
            SessionUtil.setFlashMessage(request.getSession(), "error", error);
        }
        response.sendRedirect(request.getContextPath() + "/books");
    }

    // ─── Helper ──────────────────────────────────────────────

    private Book extractBookFromRequest(HttpServletRequest request) {
        Book book = new Book();
        book.setTitle(request.getParameter("title"));
        book.setIsbn(request.getParameter("isbn"));
        book.setAuthor(request.getParameter("author"));
        book.setPublisher(request.getParameter("publisher"));
        book.setPublishedDate(DateFormatterUtil.parseDate(request.getParameter("publishedDate")));

        String genreId = request.getParameter("genreId");
        book.setGenreId(genreId != null && !genreId.isEmpty() ? Integer.parseInt(genreId) : 0);

        String rack = request.getParameter("rackNumber");
        book.setRackNumber(rack != null && !rack.isEmpty() ? Integer.parseInt(rack) : 0);

        String copies = request.getParameter("totalCopies");
        int totalCopies = copies != null && !copies.isEmpty() ? Integer.parseInt(copies) : 1;
        book.setTotalCopies(totalCopies);
        book.setAvailableCopies(totalCopies);

        book.setDescription(request.getParameter("description"));
        return book;
    }
}
