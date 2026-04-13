<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="description" content="About CollLib - Library Management System for Itahari International College">
    <title>About Us - CollLib</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css">
</head>
<body>
    <div class="page-wrapper">
        <jsp:include page="/WEB-INF/views/common/sidebar.jsp"/>

        <main class="main-content animate-fade-in">
            <div class="page-header">
                <h1>&#8505; About CollLib</h1>
                <p>Learn more about our Library Management System.</p>
            </div>

            <div class="card mb-3">
                <h2 style="margin-bottom:var(--space-lg);">Our Mission</h2>
                <p style="font-size:1.05rem;line-height:1.8;">
                    CollLib is a comprehensive web-based Library Management System designed to streamline 
                    library operations within educational institutions. Our platform enables students and 
                    administrators to manage books, track issues, and organize library resources efficiently.
                </p>
            </div>

            <div style="display:grid;grid-template-columns:1fr 1fr;gap:var(--space-lg);">
                <div class="card">
                    <h3 style="margin-bottom:var(--space-md);">&#127979; Institution</h3>
                    <p><strong>Itahari International College</strong></p>
                    <p>Affiliated with London Metropolitan University</p>
                    <p>Itahari, Sunsari, Nepal</p>
                </div>

                <div class="card">
                    <h3 style="margin-bottom:var(--space-md);">&#128187; Technology Stack</h3>
                    <ul style="color:var(--text-secondary);">
                        <li style="padding:0.3rem 0;">&#9679; Java EE (Servlets, JSP)</li>
                        <li style="padding:0.3rem 0;">&#9679; MySQL Database</li>
                        <li style="padding:0.3rem 0;">&#9679; MVC Architecture</li>
                        <li style="padding:0.3rem 0;">&#9679; CSS (Flexbox, Grid, Media Queries)</li>
                        <li style="padding:0.3rem 0;">&#9679; Apache Tomcat Server</li>
                    </ul>
                </div>
            </div>

            <div class="card mt-3">
                <h3 style="margin-bottom:var(--space-md);">&#128218; Features</h3>
                <div style="display:grid;grid-template-columns:repeat(3,1fr);gap:var(--space-lg);">
                    <div><h4>Book Catalog</h4><p>Search, filter, and browse books by genre, author, or ISBN.</p></div>
                    <div><h4>Issue Management</h4><p>Track book issues, returns, due dates, and overdue fines.</p></div>
                    <div><h4>User Portal</h4><p>Personal dashboard with borrowing history and wishlists.</p></div>
                    <div><h4>Admin Panel</h4><p>Comprehensive tools for managing books, users, and approvals.</p></div>
                    <div><h4>Reports</h4><p>Analytics on book usage, genre distribution, and availability.</p></div>
                    <div><h4>Security</h4><p>Encrypted passwords, sessions, cookies, and role-based access.</p></div>
                </div>
            </div>
        </main>
    </div>
    <script src="${pageContext.request.contextPath}/js/ui.js"></script>
</body>
</html>
