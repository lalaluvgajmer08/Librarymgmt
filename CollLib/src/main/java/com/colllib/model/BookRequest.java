package com.colllib.model;

import java.io.Serializable;
import java.util.Date;

/**
 * BookRequest entity for user book reservation requests.
 * Maps to the 'book_requests' table in the database.
 */
public class BookRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    private int requestId;
    private int userId;
    private int bookId;
    private RequestStatus status;
    private Date requestedAt;
    private Date processedAt;
    private Integer processedBy;

    // Transient fields for display
    private String bookTitle;
    private String userName;
    private String processedByName;

    /** Request status enum */
    public enum RequestStatus {
        PENDING, APPROVED, REJECTED
    }

    // ─── Constructors ────────────────────────────────────────

    public BookRequest() {
        this.status = RequestStatus.PENDING;
    }

    public BookRequest(int userId, int bookId) {
        this();
        this.userId = userId;
        this.bookId = bookId;
    }

    // ─── Getters & Setters ───────────────────────────────────

    public int getRequestId() { return requestId; }
    public void setRequestId(int requestId) { this.requestId = requestId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }

    public RequestStatus getStatus() { return status; }
    public void setStatus(RequestStatus status) { this.status = status; }

    public Date getRequestedAt() { return requestedAt; }
    public void setRequestedAt(Date requestedAt) { this.requestedAt = requestedAt; }

    public Date getProcessedAt() { return processedAt; }
    public void setProcessedAt(Date processedAt) { this.processedAt = processedAt; }

    public Integer getProcessedBy() { return processedBy; }
    public void setProcessedBy(Integer processedBy) { this.processedBy = processedBy; }

    public String getBookTitle() { return bookTitle; }
    public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getProcessedByName() { return processedByName; }
    public void setProcessedByName(String processedByName) { this.processedByName = processedByName; }

    @Override
    public String toString() {
        return "BookRequest{" +
                "requestId=" + requestId +
                ", userId=" + userId +
                ", bookId=" + bookId +
                ", status=" + status +
                '}';
    }
}
