package com.colllib.model;

import java.io.Serializable;

/**
 * Genre entity representing book categories.
 * Maps to the 'genres' table in the database.
 */
public class Genre implements Serializable {

    private static final long serialVersionUID = 1L;

    private int genreId;
    private String genreName;
    private String description;

    // Transient: count of books in this genre
    private int bookCount;

    // ─── Constructors ────────────────────────────────────────

    public Genre() {}

    public Genre(String genreName, String description) {
        this.genreName = genreName;
        this.description = description;
    }

    // ─── Getters & Setters ───────────────────────────────────

    public int getGenreId() { return genreId; }
    public void setGenreId(int genreId) { this.genreId = genreId; }

    public String getGenreName() { return genreName; }
    public void setGenreName(String genreName) { this.genreName = genreName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getBookCount() { return bookCount; }
    public void setBookCount(int bookCount) { this.bookCount = bookCount; }

    @Override
    public String toString() {
        return "Genre{" +
                "genreId=" + genreId +
                ", genreName='" + genreName + '\'' +
                '}';
    }
}
