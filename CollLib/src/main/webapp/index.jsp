<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="description" content="CollLib - A modern Library Management System for educational institutions. Manage books, track issues, and organize your library digitally.">
    <title>CollLib - Library Management System</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css">
    <style>
        /* ─── Landing Page Styles ──────────────────────────────── */
        .landing-nav {
            position: fixed;
            top: 0;
            left: 0;
            right: 0;
            height: 64px;
            background: rgba(11, 15, 26, 0.9);
            backdrop-filter: blur(20px);
            border-bottom: 1px solid var(--border);
            display: flex;
            align-items: center;
            justify-content: space-between;
            padding: 0 var(--space-2xl);
            z-index: 100;
        }

        .landing-logo {
            display: flex;
            align-items: center;
            gap: var(--space-sm);
        }

        .landing-logo .icon {
            font-size: 1.5rem;
        }

        .landing-logo h2 {
            font-size: 1.3rem;
            background: linear-gradient(135deg, var(--primary-light), var(--secondary-light));
            -webkit-background-clip: text;
            -webkit-text-fill-color: transparent;
            background-clip: text;
        }

        .landing-nav-links {
            display: flex;
            gap: var(--space-xl);
            align-items: center;
        }

        .landing-nav-links a {
            color: var(--text-secondary);
            font-weight: 500;
            font-size: 0.9rem;
            transition: color var(--transition-fast);
        }

        .landing-nav-links a:hover {
            color: var(--text);
        }

        /* Hero */
        .hero {
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            text-align: center;
            position: relative;
            overflow: hidden;
            padding-top: 64px;
        }

        .hero::before {
            content: '';
            position: absolute;
            width: 800px;
            height: 800px;
            background: radial-gradient(circle, rgba(99, 102, 241, 0.12) 0%, transparent 70%);
            top: -20%;
            right: -10%;
            animation: float 8s ease-in-out infinite;
        }

        .hero::after {
            content: '';
            position: absolute;
            width: 600px;
            height: 600px;
            background: radial-gradient(circle, rgba(236, 72, 153, 0.08) 0%, transparent 70%);
            bottom: -10%;
            left: -5%;
            animation: float 10s ease-in-out infinite reverse;
        }

        .hero-content {
            z-index: 1;
            max-width: 700px;
            padding: 0 var(--space-xl);
        }

        .hero-badge {
            display: inline-flex;
            align-items: center;
            gap: var(--space-sm);
            background: rgba(99, 102, 241, 0.1);
            border: 1px solid rgba(99, 102, 241, 0.2);
            padding: 0.4rem 1rem;
            border-radius: var(--radius-full);
            font-size: 0.8rem;
            color: var(--primary-light);
            font-weight: 500;
            margin-bottom: var(--space-xl);
        }

        .hero h1 {
            font-size: 3.5rem;
            font-weight: 800;
            line-height: 1.1;
            margin-bottom: var(--space-lg);
            background: linear-gradient(135deg, var(--text) 30%, var(--primary-light) 100%);
            -webkit-background-clip: text;
            -webkit-text-fill-color: transparent;
            background-clip: text;
        }

        .hero p {
            font-size: 1.15rem;
            color: var(--text-muted);
            margin-bottom: var(--space-2xl);
            line-height: 1.7;
        }

        .hero-buttons {
            display: flex;
            gap: var(--space-md);
            justify-content: center;
        }

        /* Features */
        .features-section {
            padding: var(--space-3xl) var(--space-2xl);
            max-width: 1200px;
            margin: 0 auto;
        }

        .features-section h2 {
            text-align: center;
            font-size: 2rem;
            margin-bottom: var(--space-sm);
        }

        .features-section > p {
            text-align: center;
            color: var(--text-muted);
            max-width: 600px;
            margin: 0 auto var(--space-3xl);
        }

        .feature-card {
            background: var(--surface);
            border: 1px solid var(--border);
            border-radius: var(--radius-lg);
            padding: var(--space-2xl);
            transition: all var(--transition-base);
            text-align: center;
        }

        .feature-card:hover {
            transform: translateY(-6px);
            box-shadow: var(--shadow-xl);
            border-color: rgba(99, 102, 241, 0.2);
        }

        .feature-icon {
            width: 64px;
            height: 64px;
            background: rgba(99, 102, 241, 0.1);
            border-radius: var(--radius-lg);
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 1.8rem;
            margin: 0 auto var(--space-lg);
        }

        .feature-card h3 {
            margin-bottom: var(--space-sm);
        }

        .feature-card p {
            color: var(--text-muted);
            font-size: 0.9rem;
        }

        /* Footer */
        .landing-footer {
            border-top: 1px solid var(--border);
            padding: var(--space-2xl);
            text-align: center;
            color: var(--text-dimmed);
            font-size: 0.85rem;
        }

        .landing-footer a {
            color: var(--primary-light);
        }
    </style>
</head>
<body>
    <!-- Navigation -->
    <nav class="landing-nav">
        <div class="landing-logo">
            <span class="icon">&#128218;</span>
            <h2>CollLib</h2>
        </div>
        <div class="landing-nav-links">
            <a href="${pageContext.request.contextPath}/about.jsp">About</a>
            <a href="${pageContext.request.contextPath}/contact.jsp">Contact</a>
            <a href="${pageContext.request.contextPath}/auth/login" class="btn btn-primary btn-sm">Sign In</a>
            <a href="${pageContext.request.contextPath}/auth/register" class="btn btn-secondary btn-sm">Register</a>
        </div>
    </nav>

    <!-- Hero Section -->
    <section class="hero" id="hero">
        <div class="hero-content">
            <div class="hero-badge">
                &#10024; Powered by Itahari International College
            </div>
            <h1>Your Library, Reimagined</h1>
            <p>
                CollLib is a modern library management platform designed for educational institutions. 
                Browse books, manage issues, track your reading, and organize your library — all in one place.
            </p>
            <div class="hero-buttons">
                <a href="${pageContext.request.contextPath}/auth/register" class="btn btn-primary btn-lg">
                    Get Started &#10132;
                </a>
                <a href="${pageContext.request.contextPath}/auth/login" class="btn btn-secondary btn-lg">
                    Sign In
                </a>
            </div>
        </div>
    </section>

    <!-- Features Section -->
    <section class="features-section" id="features">
        <h2>Why CollLib?</h2>
        <p>Everything you need to manage your library, accessible from anywhere.</p>

        <div class="features-grid">
            <div class="feature-card animate-scale-in">
                <div class="feature-icon">&#128214;</div>
                <h3>Book Catalog</h3>
                <p>Browse, search, and filter through thousands of books by title, author, ISBN, or genre.</p>
            </div>

            <div class="feature-card animate-scale-in">
                <div class="feature-icon">&#128228;</div>
                <h3>Issue & Return</h3>
                <p>Streamlined book issuance and return with automated due date tracking and fine calculation.</p>
            </div>

            <div class="feature-card animate-scale-in">
                <div class="feature-icon">&#128100;</div>
                <h3>User Management</h3>
                <p>Role-based access for admins and users. Secure registration with admin approval workflow.</p>
            </div>

            <div class="feature-card animate-scale-in">
                <div class="feature-icon">&#128202;</div>
                <h3>Analytics & Reports</h3>
                <p>Comprehensive reports on book issues, availability, popular books, and genre distribution.</p>
            </div>

            <div class="feature-card animate-scale-in">
                <div class="feature-icon">&#10084;</div>
                <h3>Wishlist</h3>
                <p>Save books to your wishlist for later. Get notified when your favorite books become available.</p>
            </div>

            <div class="feature-card animate-scale-in">
                <div class="feature-icon">&#128274;</div>
                <h3>Secure Access</h3>
                <p>Encrypted passwords, session management, cookies, and role-based authorization filters.</p>
            </div>
        </div>
    </section>

    <!-- Footer -->
    <footer class="landing-footer">
        <p>&copy; 2026 CollLib - Library Management System. Built for 
           <a href="#">Itahari International College</a>. All rights reserved.</p>
    </footer>

    <script src="${pageContext.request.contextPath}/js/ui.js"></script>
</body>
</html>
