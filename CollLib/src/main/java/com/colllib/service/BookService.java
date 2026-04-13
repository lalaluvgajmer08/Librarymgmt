package com.colllib.service;

import com.colllib.dao.BookDAO;
import com.colllib.dao.BookRequestDAO;
import com.colllib.dao.IssueDAO;
import com.colllib.model.Book;
import com.colllib.model.BookIssue;
import com.colllib.model.BookRequest;
import com.colllib.util.DateFormatterUtil;
import com.colllib.util.ValidationUtil;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Service layer for book management business logic.
 */
public class BookService {

    private final BookDAO bookDAO = new BookDAO();
    private final IssueDAO issueDAO = new IssueDAO();
    private final BookRequestDAO requestDAO = new BookRequestDAO();

    private static final BigDecimal FINE_PER_DAY = new BigDecimal("5.00"); // Rs.5 per day

    // ─── Book CRUD ───────────────────────────────────────────

    /**
     * Add a new book with validation.
     */
    public List<String> addBook(Book book) throws SQLException {
        List<String> errors = new ArrayList<>();

        if (ValidationUtil.isEmpty(book.getTitle())) {
            errors.add("Book title is required.");
        }
        if (!ValidationUtil.isValidISBN(book.getIsbn())) {
            errors.add("Please enter a valid ISBN (10 or 13 digits).");
        }
        if (ValidationUtil.isEmpty(book.getAuthor())) {
            errors.add("Author name is required.");
        }
        if (book.getGenreId() <= 0) {
            errors.add("Please select a genre.");
        }
        if (book.getTotalCopies() <= 0) {
            errors.add("Total copies must be at least 1.");
        }

        // Check ISBN uniqueness
        if (errors.isEmpty() && bookDAO.existsByIsbn(book.getIsbn())) {
            errors.add("A book with this ISBN already exists.");
        }

        if (errors.isEmpty()) {
            book.setAvailableCopies(book.getTotalCopies());
            int bookId = bookDAO.createBook(book);
            if (bookId <= 0) {
                errors.add("Failed to add book. Please try again.");
            } else {
                book.setBookId(bookId);
            }
        }

        return errors;
    }

    /**
     * Update an existing book with validation.
     */
    public List<String> updateBook(Book book) throws SQLException {
        List<String> errors = new ArrayList<>();

        if (ValidationUtil.isEmpty(book.getTitle())) {
            errors.add("Book title is required.");
        }
        if (!ValidationUtil.isValidISBN(book.getIsbn())) {
            errors.add("Please enter a valid ISBN (10 or 13 digits).");
        }

        // Check ISBN uniqueness (excluding current book)
        if (errors.isEmpty() && bookDAO.existsByIsbnExcluding(book.getIsbn(), book.getBookId())) {
            errors.add("Another book with this ISBN already exists.");
        }

        if (errors.isEmpty()) {
            if (!bookDAO.updateBook(book)) {
                errors.add("Failed to update book.");
            }
        }
        return errors;
    }

    /**
     * Delete a book (only if no active issues).
     */
    public String deleteBook(int bookId) throws SQLException {
        if (bookDAO.hasActiveIssues(bookId)) {
            return "Cannot delete book: it has active issues. Return all copies first.";
        }
        if (!bookDAO.deleteBook(bookId)) {
            return "Failed to delete book.";
        }
        return null; // success
    }

    public Book getBook(int bookId) throws SQLException {
        return bookDAO.findById(bookId);
    }

    public List<Book> getAllBooks() throws SQLException {
        return bookDAO.findAll();
    }

    public List<Book> getBooksPaginated(int page, int pageSize) throws SQLException {
        return bookDAO.findAll(page, pageSize);
    }

    public List<Book> getBooksByGenre(int genreId) throws SQLException {
        return bookDAO.findByGenre(genreId);
    }

    public List<Book> searchBooks(String keyword) throws SQLException {
        return bookDAO.searchBooks(keyword);
    }

    // ─── Book Issue/Return ───────────────────────────────────

    /**
     * Issue a book to a user.
     */
    public String issueBook(int bookId, int userId, int adminId, Date dueDate) throws SQLException {
        Book book = bookDAO.findById(bookId);
        if (book == null) return "Book not found.";
        if (!book.isAvailable()) return "No available copies of this book.";
        if (dueDate == null || dueDate.before(new Date())) return "Due date must be in the future.";

        BookIssue issue = new BookIssue(bookId, userId, adminId, dueDate);
        int issueId = issueDAO.createIssue(issue);
        // Note: The trigger in DB will auto-decrement available_copies

        return issueId > 0 ? null : "Failed to issue book.";
    }

    /**
     * Return a book and calculate fine.
     */
    public String returnBook(int issueId) throws SQLException {
        BookIssue issue = issueDAO.findById(issueId);
        if (issue == null) return "Issue record not found.";
        if (issue.getStatus() != BookIssue.IssueStatus.ISSUED) return "This book has already been returned.";

        // Calculate fine for overdue
        BigDecimal fine = BigDecimal.ZERO;
        if (DateFormatterUtil.isOverdue(issue.getDueDate())) {
            long overdueDays = DateFormatterUtil.getOverdueDays(issue.getDueDate());
            fine = FINE_PER_DAY.multiply(new BigDecimal(overdueDays));
        }

        // Process return - trigger will auto-increment available_copies
        if (!issueDAO.returnBook(issueId, fine)) {
            return "Failed to process return.";
        }
        return null; // success
    }

    // ─── Book Requests ───────────────────────────────────────

    /**
     * User requests a book.
     */
    public String requestBook(int userId, int bookId) throws SQLException {
        // Check if already has pending request
        if (requestDAO.hasPendingRequest(userId, bookId)) {
            return "You already have a pending request for this book.";
        }

        BookRequest request = new BookRequest(userId, bookId);
        int requestId = requestDAO.createRequest(request);
        return requestId > 0 ? null : "Failed to submit request.";
    }

    /**
     * Admin processes a book request.
     */
    public String processRequest(int requestId, String status, int adminId) throws SQLException {
        if (!requestDAO.processRequest(requestId, status, adminId)) {
            return "Failed to process request.";
        }
        return null;
    }
}
