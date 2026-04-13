-- ============================================================
-- CollLib - Seed Data
-- Default admin account & sample data
-- ============================================================

USE colllib_db;

-- ============================================================
-- DEFAULT ADMIN ACCOUNT
-- Email: admin@colllib.com | Password: Admin@123
--
-- Hash computed as: SHA2(CONCAT(salt, password), 256)
-- This matches Java: EncryptionUtil.hashPassword(password, salt)
--   where hashPassword does: SHA256(salt + password)
-- ============================================================
SET @admin_salt  = 'a1b2c3d4e5f6a7b8a1b2c3d4e5f6a7b8';
SET @user1_salt  = 'b2c3d4e5f6a7b8c9b2c3d4e5f6a7b8c9';
SET @user2_salt  = 'c3d4e5f6a7b8c9d0c3d4e5f6a7b8c9d0';
SET @user3_salt  = 'd4e5f6a7b8c9d0e1d4e5f6a7b8c9d0e1';

INSERT INTO users (full_name, email, phone, password_hash, password_salt, date_of_birth, address, role, status)
VALUES (
    'System Administrator',
    'admin@colllib.com',
    '9800000000',
    SHA2(CONCAT(@admin_salt, 'Admin@123'), 256),
    @admin_salt,
    '1990-01-01',
    'Itahari, Nepal',
    'ADMIN',
    'APPROVED'
);

-- ============================================================
-- GENRES
-- ============================================================
INSERT INTO genres (genre_name, description) VALUES
('Fiction',        'Literary works created from the imagination'),
('Non-Fiction',    'Works based on real events, people, and facts'),
('Science',        'Books covering scientific topics and research'),
('Technology',     'Computing, engineering, and tech-related books'),
('History',        'Historical events, periods, and civilizations'),
('Mathematics',    'Pure and applied mathematics texts'),
('Literature',     'Classic and modern literary works'),
('Biography',      'Life stories of notable individuals'),
('Philosophy',     'Philosophical works and critical thinking'),
('Art & Design',   'Visual arts, graphic design, and creative works'),
('Business',       'Entrepreneurship, management, and finance'),
('Self-Help',      'Personal development and motivational books');

-- ============================================================
-- SAMPLE BOOKS
-- ============================================================
INSERT INTO books (title, isbn, author, publisher, published_date, genre_id, rack_number, total_copies, available_copies, description) VALUES
('Clean Code',                     '9780132350884', 'Robert C. Martin',   'Prentice Hall',    '2008-08-01', 4, 1, 5, 5, 'A handbook of agile software craftsmanship.'),
('The Pragmatic Programmer',       '9780135957059', 'David Thomas',       'Addison-Wesley',   '2019-09-13', 4, 1, 3, 3, 'Classic tips for software developers.'),
('Introduction to Algorithms',     '9780262046305', 'Thomas H. Cormen',   'MIT Press',        '2022-04-05', 4, 2, 4, 4, 'Comprehensive textbook on algorithms.'),
('Design Patterns',                '9780201633610', 'Erich Gamma',        'Addison-Wesley',   '1994-10-31', 4, 2, 3, 3, 'Elements of reusable object-oriented software.'),
('To Kill a Mockingbird',          '9780061120084', 'Harper Lee',         'HarperCollins',    '1960-07-11', 1, 3, 6, 6, 'A novel about racial injustice in the American South.'),
('1984',                           '9780451524935', 'George Orwell',      'Signet Classics',  '1949-06-08', 1, 3, 4, 4, 'A dystopian novel exploring totalitarianism.'),
('A Brief History of Time',        '9780553380163', 'Stephen Hawking',    'Bantam Books',     '1988-04-01', 3, 4, 3, 3, 'Exploration of cosmology and the nature of time.'),
('Sapiens',                        '9780062316097', 'Yuval Noah Harari',  'Harper',           '2015-02-10', 5, 5, 5, 5, 'A brief history of humankind.'),
('The Art of War',                 '9781590302255', 'Sun Tzu',            'Shambhala',        '2005-01-11', 9, 6, 2, 2, 'Ancient Chinese military treatise.'),
('Steve Jobs',                     '9781451648539', 'Walter Isaacson',    'Simon & Schuster', '2011-10-24', 8, 7, 3, 3, 'Biography of Apple co-founder Steve Jobs.'),
('Thinking, Fast and Slow',        '9780374533557', 'Daniel Kahneman',    'FSG',              '2011-10-25', 12, 8, 4, 4, 'Exploration of the two systems that drive thinking.'),
('The Lean Startup',               '9780307887894', 'Eric Ries',          'Crown Business',   '2011-09-13', 11, 9, 3, 3, 'Continuous innovation for building businesses.'),
('Calculus: Early Transcendentals','9781285741550', 'James Stewart',      'Cengage Learning', '2015-01-01', 6, 10, 4, 4, 'Comprehensive calculus textbook.'),
('Pride and Prejudice',            '9780141439518', 'Jane Austen',        'Penguin Classics',  '2002-12-31', 7, 3, 3, 3, 'A classic novel of manners and romance.'),
('The Design of Everyday Things',  '9780465050659', 'Don Norman',         'Basic Books',      '2013-11-05', 10, 1, 2, 2, 'Human-centered design classic.');

-- ============================================================
-- SAMPLE USERS (Password: User@123 for all)
-- Hashes computed as SHA2(CONCAT(salt, 'User@123'), 256)
-- ============================================================
INSERT INTO users (full_name, email, phone, password_hash, password_salt, date_of_birth, address, role, status)
VALUES
('Luv Kumar Gajmer', 'luv@student.iic.edu.np',   '9801234567',
  SHA2(CONCAT(@user1_salt, 'User@123'), 256), @user1_salt,
  '2002-05-15', 'Itahari-6, Sunsari', 'USER', 'APPROVED'),

('Hemraj Dahal',     'hemraj@student.iic.edu.np', '9807654321',
  SHA2(CONCAT(@user2_salt, 'User@123'), 256), @user2_salt,
  '2001-08-22', 'Dharan-5, Sunsari', 'USER', 'APPROVED'),

('Sita Sharma',      'sita@student.iic.edu.np',   '9812345678',
  SHA2(CONCAT(@user3_salt, 'User@123'), 256), @user3_salt,
  '2003-01-10', 'Biratnagar-3, Morang', 'USER', 'PENDING');

-- Academic info for sample users (user_id 2, 3, 4)
INSERT INTO academic_info (user_id, student_id, course_enrolled, level, year) VALUES
(2, '22085431', 'BSc (Hons) Computing', 'Level 6', 2),
(3, '22085432', 'BSc (Hons) Computing', 'Level 6', 2),
(4, '22085433', 'BSc (Hons) Computing', 'Level 5', 1);

-- ============================================================
-- SAMPLE BOOK ISSUES
-- ============================================================
INSERT INTO book_issues (book_id, user_id, issued_by, issue_date, due_date, status) VALUES
(1, 2, 1, '2026-03-20', '2026-04-03', 'ISSUED'),
(5, 2, 1, '2026-03-15', '2026-03-29', 'ISSUED'),
(7, 3, 1, '2026-03-10', '2026-03-24', 'ISSUED');

-- Sync available copies (trigger won't fire for direct inserts above)
UPDATE books SET available_copies = available_copies - 1 WHERE book_id IN (1, 5, 7);

-- ============================================================
-- SAMPLE WISHLISTS
-- ============================================================
INSERT INTO wishlists (user_id, book_id) VALUES
(2, 3),
(2, 9),
(3, 1),
(3, 12);

-- ============================================================
-- SAMPLE BOOK REQUESTS
-- ============================================================
INSERT INTO book_requests (user_id, book_id, status) VALUES
(2, 4, 'PENDING'),
(3, 6, 'PENDING');
