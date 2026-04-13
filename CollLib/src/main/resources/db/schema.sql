-- ============================================================
-- CollLib - Library Management System
-- Database Schema (MySQL 8.0+)
-- Normalized to 3NF with proper constraints & indexing
-- ============================================================

DROP DATABASE IF EXISTS colllib_db;
CREATE DATABASE colllib_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE colllib_db;

-- ============================================================
-- 1. USERS TABLE
-- Stores all user accounts (both admin and regular users)
-- ============================================================
CREATE TABLE users (
    user_id       INT AUTO_INCREMENT PRIMARY KEY,
    full_name     VARCHAR(100)   NOT NULL,
    email         VARCHAR(150)   NOT NULL,
    phone         VARCHAR(20)    NOT NULL,
    password_hash VARCHAR(255)   NOT NULL,
    password_salt VARCHAR(64)    NOT NULL,
    date_of_birth DATE           NULL,
    address       VARCHAR(255)   NULL,
    profile_image VARCHAR(255)   DEFAULT 'default-avatar.png',
    role          ENUM('ADMIN', 'USER') NOT NULL DEFAULT 'USER',
    status        ENUM('PENDING', 'APPROVED', 'REJECTED') NOT NULL DEFAULT 'PENDING',
    created_at    DATETIME       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at    DATETIME       NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT uk_users_email UNIQUE (email),
    CONSTRAINT uk_users_phone UNIQUE (phone)
) ENGINE=InnoDB;

CREATE INDEX idx_users_role   ON users(role);
CREATE INDEX idx_users_status ON users(status);

-- ============================================================
-- 2. ACADEMIC INFO TABLE
-- Stores student academic details (separated for normalization)
-- ============================================================
CREATE TABLE academic_info (
    academic_id     INT AUTO_INCREMENT PRIMARY KEY,
    user_id         INT          NOT NULL,
    student_id      VARCHAR(50)  NOT NULL,
    course_enrolled VARCHAR(100) NOT NULL,
    level           VARCHAR(50)  NOT NULL,
    year            INT          NOT NULL,

    CONSTRAINT uk_academic_student_id UNIQUE (student_id),
    CONSTRAINT fk_academic_user
        FOREIGN KEY (user_id) REFERENCES users(user_id)
        ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB;

-- ============================================================
-- 3. GENRES TABLE
-- Book genre categories
-- ============================================================
CREATE TABLE genres (
    genre_id    INT AUTO_INCREMENT PRIMARY KEY,
    genre_name  VARCHAR(50) NOT NULL,
    description VARCHAR(255) NULL,

    CONSTRAINT uk_genres_name UNIQUE (genre_name)
) ENGINE=InnoDB;

-- ============================================================
-- 4. BOOKS TABLE
-- Main book catalog with availability tracking
-- ============================================================
CREATE TABLE books (
    book_id          INT AUTO_INCREMENT PRIMARY KEY,
    title            VARCHAR(255) NOT NULL,
    isbn             VARCHAR(20)  NOT NULL,
    author           VARCHAR(150) NOT NULL,
    publisher        VARCHAR(150) NULL,
    published_date   DATE         NULL,
    genre_id         INT          NOT NULL,
    rack_number      INT          NOT NULL DEFAULT 0,
    total_copies     INT          NOT NULL DEFAULT 1,
    available_copies INT          NOT NULL DEFAULT 1,
    cover_image      VARCHAR(255) DEFAULT 'default-book.png',
    description      TEXT         NULL,
    created_at       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT uk_books_isbn UNIQUE (isbn),
    CONSTRAINT fk_books_genre
        FOREIGN KEY (genre_id) REFERENCES genres(genre_id)
        ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT chk_books_copies
        CHECK (available_copies >= 0 AND available_copies <= total_copies)
) ENGINE=InnoDB;

CREATE INDEX idx_books_title  ON books(title);
CREATE INDEX idx_books_author ON books(author);
CREATE INDEX idx_books_isbn   ON books(isbn);
CREATE INDEX idx_books_genre  ON books(genre_id);

-- ============================================================
-- 5. BOOK ISSUES TABLE
-- Tracks book issuance and returns
-- ============================================================
CREATE TABLE book_issues (
    issue_id    INT AUTO_INCREMENT PRIMARY KEY,
    book_id     INT  NOT NULL,
    user_id     INT  NOT NULL,
    issued_by   INT  NOT NULL,
    issue_date  DATE NOT NULL DEFAULT (CURRENT_DATE),
    due_date    DATE NOT NULL,
    return_date DATE NULL,
    status      ENUM('ISSUED', 'RETURNED', 'OVERDUE') NOT NULL DEFAULT 'ISSUED',
    fine_amount DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    created_at  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_issues_book
        FOREIGN KEY (book_id) REFERENCES books(book_id)
        ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT fk_issues_user
        FOREIGN KEY (user_id) REFERENCES users(user_id)
        ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT fk_issues_admin
        FOREIGN KEY (issued_by) REFERENCES users(user_id)
        ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB;

CREATE INDEX idx_issues_user   ON book_issues(user_id, status);
CREATE INDEX idx_issues_book   ON book_issues(book_id);
CREATE INDEX idx_issues_status ON book_issues(status);

-- ============================================================
-- 6. WISHLISTS TABLE
-- User wishlists (persisted from session)
-- ============================================================
CREATE TABLE wishlists (
    wishlist_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id     INT      NOT NULL,
    book_id     INT      NOT NULL,
    added_at    DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_wishlist_user
        FOREIGN KEY (user_id) REFERENCES users(user_id)
        ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT fk_wishlist_book
        FOREIGN KEY (book_id) REFERENCES books(book_id)
        ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT uk_wishlist_entry UNIQUE (user_id, book_id)
) ENGINE=InnoDB;

-- ============================================================
-- 7. BOOK REQUESTS TABLE
-- Users can apply/request for available books
-- ============================================================
CREATE TABLE book_requests (
    request_id   INT AUTO_INCREMENT PRIMARY KEY,
    user_id      INT  NOT NULL,
    book_id      INT  NOT NULL,
    status       ENUM('PENDING', 'APPROVED', 'REJECTED') NOT NULL DEFAULT 'PENDING',
    requested_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    processed_at DATETIME NULL,
    processed_by INT      NULL,

    CONSTRAINT fk_request_user
        FOREIGN KEY (user_id) REFERENCES users(user_id)
        ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT fk_request_book
        FOREIGN KEY (book_id) REFERENCES books(book_id)
        ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT fk_request_admin
        FOREIGN KEY (processed_by) REFERENCES users(user_id)
        ON DELETE SET NULL ON UPDATE CASCADE
) ENGINE=InnoDB;

CREATE INDEX idx_requests_status ON book_requests(status);
CREATE INDEX idx_requests_user   ON book_requests(user_id);

-- ============================================================
-- TRIGGER: Auto-decrement available_copies on issue
-- ============================================================
DELIMITER //

CREATE TRIGGER trg_after_issue_insert
AFTER INSERT ON book_issues
FOR EACH ROW
BEGIN
    UPDATE books
    SET available_copies = available_copies - 1
    WHERE book_id = NEW.book_id;
END //

-- ============================================================
-- TRIGGER: Auto-increment available_copies on return
-- ============================================================
CREATE TRIGGER trg_after_issue_return
AFTER UPDATE ON book_issues
FOR EACH ROW
BEGIN
    IF OLD.status = 'ISSUED' AND NEW.status = 'RETURNED' THEN
        UPDATE books
        SET available_copies = available_copies + 1
        WHERE book_id = NEW.book_id;
    END IF;
END //

DELIMITER ;
