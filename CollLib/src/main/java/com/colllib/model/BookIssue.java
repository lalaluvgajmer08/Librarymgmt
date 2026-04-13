package com.colllib.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * BookIssue entity tracking book issuance and returns.
 * Maps to the 'book_issues' table in the database.
 */
public class BookIssue implements Serializable {

    private static final long serialVersionUID = 1L;

    private int issueId;
    private int bookId;
    private int userId;
    private int issuedBy;
    private Date issueDate;
    private Date dueDate;
    private Date returnDate;
    private IssueStatus status;
    private BigDecimal fineAmount;
    private Date createdAt;

    // Transient fields for display
    private String bookTitle;
    private String userName;
    private String issuedByName;

    /** Issue status enum */
    public enum IssueStatus {
        ISSUED, RETURNED, OVERDUE
    }

    // ─── Constructors ────────────────────────────────────────

    public BookIssue() {
        this.status = IssueStatus.ISSUED;
        this.fineAmount = BigDecimal.ZERO;
    }

    public BookIssue(int bookId, int userId, int issuedBy, Date dueDate) {
        this();
        this.bookId = bookId;
        this.userId = userId;
        this.issuedBy = issuedBy;
        this.dueDate = dueDate;
        this.issueDate = new Date();
    }

    // ─── Getters & Setters ───────────────────────────────────

    public int getIssueId() { return issueId; }
    public void setIssueId(int issueId) { this.issueId = issueId; }

    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getIssuedBy() { return issuedBy; }
    public void setIssuedBy(int issuedBy) { this.issuedBy = issuedBy; }

    public Date getIssueDate() { return issueDate; }
    public void setIssueDate(Date issueDate) { this.issueDate = issueDate; }

    public Date getDueDate() { return dueDate; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }

    public Date getReturnDate() { return returnDate; }
    public void setReturnDate(Date returnDate) { this.returnDate = returnDate; }

    public IssueStatus getStatus() { return status; }
    public void setStatus(IssueStatus status) { this.status = status; }

    public BigDecimal getFineAmount() { return fineAmount; }
    public void setFineAmount(BigDecimal fineAmount) { this.fineAmount = fineAmount; }

    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }

    public String getBookTitle() { return bookTitle; }
    public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getIssuedByName() { return issuedByName; }
    public void setIssuedByName(String issuedByName) { this.issuedByName = issuedByName; }

    // ─── Utility Methods ─────────────────────────────────────

    public boolean isOverdue() {
        return this.status == IssueStatus.ISSUED && new Date().after(this.dueDate);
    }

    @Override
    public String toString() {
        return "BookIssue{" +
                "issueId=" + issueId +
                ", bookId=" + bookId +
                ", userId=" + userId +
                ", status=" + status +
                ", dueDate=" + dueDate +
                '}';
    }
}
