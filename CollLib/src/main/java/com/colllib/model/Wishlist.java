package com.colllib.model;

import java.io.Serializable;
import java.util.Date;

/**
 * Wishlist entity for user book wishlists.
 * Maps to the 'wishlists' table in the database.
 */
public class Wishlist implements Serializable {

    private static final long serialVersionUID = 1L;

    private int wishlistId;
    private int userId;
    private int bookId;
    private Date addedAt;

    // Transient fields for display
    private String bookTitle;
    private String bookAuthor;
    private String bookIsbn;
    private boolean bookAvailable;

    // ─── Constructors ────────────────────────────────────────

    public Wishlist() {}

    public Wishlist(int userId, int bookId) {
        this.userId = userId;
        this.bookId = bookId;
    }

    // ─── Getters & Setters ───────────────────────────────────

    public int getWishlistId() { return wishlistId; }
    public void setWishlistId(int wishlistId) { this.wishlistId = wishlistId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }

    public Date getAddedAt() { return addedAt; }
    public void setAddedAt(Date addedAt) { this.addedAt = addedAt; }

    public String getBookTitle() { return bookTitle; }
    public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }

    public String getBookAuthor() { return bookAuthor; }
    public void setBookAuthor(String bookAuthor) { this.bookAuthor = bookAuthor; }

    public String getBookIsbn() { return bookIsbn; }
    public void setBookIsbn(String bookIsbn) { this.bookIsbn = bookIsbn; }

    public boolean isBookAvailable() { return bookAvailable; }
    public void setBookAvailable(boolean bookAvailable) { this.bookAvailable = bookAvailable; }

    @Override
    public String toString() {
        return "Wishlist{" +
                "wishlistId=" + wishlistId +
                ", userId=" + userId +
                ", bookId=" + bookId +
                '}';
    }
}
