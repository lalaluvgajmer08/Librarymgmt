<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Dashboard - CollLib</title>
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
                <h1>&#128202; Admin Dashboard</h1>
                <p>Overview of your library system at a glance.</p>
            </div>

            <!-- Stats Grid -->
            <div class="stats-grid">
                <div class="stat-card primary">
                    <div class="stat-icon">&#128214;</div>
                    <div class="stat-info">
                        <h4>${stats.totalBooks}</h4>
                        <p>Total Books</p>
                    </div>
                </div>

                <div class="stat-card success">
                    <div class="stat-icon">&#9989;</div>
                    <div class="stat-info">
                        <h4>${stats.availableBooks}</h4>
                        <p>Available</p>
                    </div>
                </div>

                <div class="stat-card warning">
                    <div class="stat-icon">&#128228;</div>
                    <div class="stat-info">
                        <h4>${stats.activeIssues}</h4>
                        <p>Active Issues</p>
                    </div>
                </div>

                <div class="stat-card danger">
                    <div class="stat-icon">&#9888;</div>
                    <div class="stat-info">
                        <h4>${stats.overdueBooks}</h4>
                        <p>Overdue</p>
                    </div>
                </div>

                <div class="stat-card info">
                    <div class="stat-icon">&#128101;</div>
                    <div class="stat-info">
                        <h4>${stats.totalUsers}</h4>
                        <p>Total Users</p>
                    </div>
                </div>

                <div class="stat-card secondary">
                    <div class="stat-icon">&#9203;</div>
                    <div class="stat-info">
                        <h4>${stats.pendingApprovals}</h4>
                        <p>Pending Approvals</p>
                    </div>
                </div>
            </div>

            <!-- Quick Actions -->
            <div class="card mb-3" style="display:flex;gap:var(--space-md);padding:var(--space-lg);flex-wrap:wrap;">
                <a href="${pageContext.request.contextPath}/books/add" class="btn btn-primary">
                    &#10133; Add New Book
                </a>
                <a href="${pageContext.request.contextPath}/admin/issue-book" class="btn btn-success">
                    &#128228; Issue Book
                </a>
                <a href="${pageContext.request.contextPath}/admin/users?filter=pending" class="btn btn-warning">
                    &#9203; Pending Approvals (${stats.pendingApprovals})
                </a>
                <a href="${pageContext.request.contextPath}/admin/reports" class="btn btn-secondary">
                    &#128202; View Reports
                </a>
            </div>

            <!-- Recent Issues Table -->
            <div class="card">
                <div class="card-header">
                    <h3>&#128228; Recent Book Issues</h3>
                    <a href="${pageContext.request.contextPath}/admin/issue-book" class="btn btn-ghost btn-sm">
                        View All &#10132;
                    </a>
                </div>
                <div class="table-container">
                    <table>
                        <thead>
                            <tr>
                                <th>Book</th>
                                <th>User</th>
                                <th>Issue Date</th>
                                <th>Due Date</th>
                                <th>Status</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="issue" items="${recentIssues}" end="9">
                                <tr>
                                    <td><strong>${issue.bookTitle}</strong></td>
                                    <td>${issue.userName}</td>
                                    <td>${issue.issueDate}</td>
                                    <td>${issue.dueDate}</td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${issue.status == 'ISSUED'}">
                                                <span class="badge badge-info">Issued</span>
                                            </c:when>
                                            <c:when test="${issue.status == 'RETURNED'}">
                                                <span class="badge badge-success">Returned</span>
                                            </c:when>
                                            <c:when test="${issue.status == 'OVERDUE'}">
                                                <span class="badge badge-danger">Overdue</span>
                                            </c:when>
                                        </c:choose>
                                    </td>
                                </tr>
                            </c:forEach>
                            <c:if test="${empty recentIssues}">
                                <tr><td colspan="5" class="text-center text-muted" style="padding:2rem;">No issues found.</td></tr>
                            </c:if>
                        </tbody>
                    </table>
                </div>
            </div>

            <!-- Most Issued Books -->
            <div class="card mt-3">
                <div class="card-header">
                    <h3>&#11088; Most Issued Books</h3>
                </div>
                <div class="table-container">
                    <table>
                        <thead>
                            <tr>
                                <th>#</th>
                                <th>Book Title</th>
                                <th>Author</th>
                                <th>Times Issued</th>
                                <th>Popularity</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="book" items="${mostIssued}" varStatus="idx">
                                <tr>
                                    <td>${idx.index + 1}</td>
                                    <td><strong>${book[1]}</strong></td>
                                    <td>${book[2]}</td>
                                    <td>${book[3]}</td>
                                    <td>
                                        <div style="background:var(--surface-light);border-radius:var(--radius-full);height:8px;width:100%;max-width:150px;">
                                            <div style="background:linear-gradient(90deg,var(--primary),var(--secondary));height:100%;border-radius:var(--radius-full);width:${book[3] * 20 > 100 ? 100 : book[3] * 20}%;transition:width 1s ease;"></div>
                                        </div>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>
        </main>
    </div>

    <script src="${pageContext.request.contextPath}/js/ui.js"></script>
</body>
</html>
