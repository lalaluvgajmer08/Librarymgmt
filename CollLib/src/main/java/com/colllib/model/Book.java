package com.colllib.model;

import java.io.Serializable;
import java.util.Date;

/**
 * Book entity representing a book in the library catalog.
 * Maps to the 'books' table in the database.
 */
public class Book implements Serializable {

    private static final long serialVersionUID = 1L;

    private int bookId;
    private String title;
    private String isbn;
    private String author;
    private String publisher;
    private Date publishedDate;
    private int genreId;
    private int rackNumber;
    private int totalCopies;
    private int availableCopies;
    private String coverImage;
    private String description;
    private Date createdAt;
    private Date updatedAt;

    // Transient field for display purposes
    private String genreName;

    // ─── Constructors ────────────────────────────────────────

    public Book() {
        this.totalCopies = 1;
        this.availableCopies = 1;
        this.coverImage = "default-book.png";
    }

    public Book(String title, String isbn, String author, int genreId) {
        this();
        this.title = title;
        this.isbn = isbn;
        this.author = author;
        this.genreId = genreId;
    }

    // ─── Getters & Setters ───────────────────────────────────

    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getPublisher() { return publisher; }
    public void setPublisher(String publisher) { this.publisher = publisher; }

    public Date getPublishedDate() { return publishedDate; }
    public void setPublishedDate(Date publishedDate) { this.publishedDate = publishedDate; }

    public int getGenreId() { return genreId; }
    public void setGenreId(int genreId) { this.genreId = genreId; }

    public int getRackNumber() { return rackNumber; }
    public void setRackNumber(int rackNumber) { this.rackNumber = rackNumber; }

    public int getTotalCopies() { return totalCopies; }
    public void setTotalCopies(int totalCopies) { this.totalCopies = totalCopies; }

    public int getAvailableCopies() { return availableCopies; }
    public void setAvailableCopies(int availableCopies) { this.availableCopies = availableCopies; }

    public String getCoverImage() { return coverImage; }
    public void setCoverImage(String coverImage) { this.coverImage = coverImage; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }

    public Date getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Date updatedAt) { this.updatedAt = updatedAt; }

    public String getGenreName() { return genreName; }
    public void setGenreName(String genreName) { this.genreName = genreName; }

    // ─── Utility Methods ─────────────────────────────────────

    public boolean isAvailable() {
        return this.availableCopies > 0;
    }

    @Override
    public String toString() {
        return "Book{" +
                "bookId=" + bookId +
                ", title='" + title + '\'' +
                ", isbn='" + isbn + '\'' +
                ", author='" + author + '\'' +
                ", available=" + availableCopies + "/" + totalCopies +
                '}';
    }
}
