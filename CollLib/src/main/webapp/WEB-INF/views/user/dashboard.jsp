<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Dashboard - CollLib</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css">
</head>
<body>
    <div class="page-wrapper">
        <jsp:include page="/WEB-INF/views/common/sidebar.jsp">
            <jsp:param name="page" value="dashboard"/>
        </jsp:include>

        <main class="main-content animate-fade-in">
            <div class="page-header">
                <h1>&#128075; Welcome, ${user.fullName}!</h1>
                <p>Here's your library activity at a glance.</p>
            </div>

            <!-- Stats -->
            <div class="stats-grid">
                <div class="stat-card primary">
                    <div class="stat-icon">&#128214;</div>
                    <div class="stat-info">
                        <h4>${dashData.activeIssues}</h4>
                        <p>Books Borrowed</p>
                    </div>
                </div>
                <div class="stat-card secondary">
                    <div class="stat-icon">&#10084;</div>
                    <div class="stat-info">
                        <h4>${dashData.wishlistCount}</h4>
                        <p>In Wishlist</p>
                    </div>
                </div>
            </div>

            <!-- Quick Actions -->
            <div class="card mb-3" style="display:flex;gap:var(--space-md);padding:var(--space-lg);flex-wrap:wrap;">
                <a href="${pageContext.request.contextPath}/books/search" class="btn btn-primary">
                    &#128269; Browse Books
                </a>
                <a href="${pageContext.request.contextPath}/user/my-books" class="btn btn-secondary">
                    &#128218; My Books
                </a>
                <a href="${pageContext.request.contextPath}/wishlist" class="btn btn-secondary">
                    &#10084; My Wishlist
                </a>
                <a href="${pageContext.request.contextPath}/user/profile" class="btn btn-secondary">
                    &#128100; My Profile
                </a>
            </div>

            <!-- Currently Borrowed Books -->
            <div class="card mb-3">
                <div class="card-header">
                    <h3>&#128214; Currently Borrowed</h3>
                    <a href="${pageContext.request.contextPath}/user/my-books" class="btn btn-ghost btn-sm">View All &#10132;</a>
                </div>
                <c:choose>
                    <c:when test="${not empty dashData.issuedBooks}">
                        <div class="table-container">
                            <table>
                                <thead>
                                    <tr><th>Book</th><th>Issue Date</th><th>Due Date</th><th>Status</th></tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="issue" items="${dashData.issuedBooks}">
                                        <tr>
                                            <td><strong>${issue.bookTitle}</strong></td>
                                            <td>${issue.issueDate}</td>
                                            <td class="${issue.overdue ? 'text-danger' : ''}">${issue.dueDate}</td>
                                            <td>
                                                <c:choose>
                                                    <c:when test="${issue.overdue}">
                                                        <span class="badge badge-danger">Overdue!</span>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <span class="badge badge-info">Issued</span>
                                                    </c:otherwise>
                                                </c:choose>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="empty-state">
                            <div class="empty-icon">&#128218;</div>
                            <h3>No books borrowed</h3>
                            <p>Browse the catalog and find something to read!</p>
                            <a href="${pageContext.request.contextPath}/books/search" class="btn btn-primary mt-2">Browse Books</a>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>

            <!-- Wishlist Preview -->
            <div class="card">
                <div class="card-header">
                    <h3>&#10084; My Wishlist</h3>
                    <a href="${pageContext.request.contextPath}/wishlist" class="btn btn-ghost btn-sm">View All &#10132;</a>
                </div>
                <c:choose>
                    <c:when test="${not empty wishlist}">
                        <div class="table-container">
                            <table>
                                <thead><tr><th>Book</th><th>Author</th><th>Available?</th></tr></thead>
                                <tbody>
                                    <c:forEach var="wl" items="${wishlist}" end="4">
                                        <tr>
                                            <td><strong>${wl.bookTitle}</strong></td>
                                            <td>${wl.bookAuthor}</td>
                                            <td><span class="badge ${wl.bookAvailable ? 'badge-success' : 'badge-danger'}">${wl.bookAvailable ? 'Available' : 'Unavailable'}</span></td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="empty-state" style="padding:var(--space-xl);">
                            <p class="text-muted">Your wishlist is empty. Add books while browsing!</p>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </main>
    </div>
    <script src="${pageContext.request.contextPath}/js/ui.js"></script>
</body>
</html>
