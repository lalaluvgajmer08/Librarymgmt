<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Reports - CollLib Admin</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css">
    <style>
        .chart-bar {
            display: flex; align-items: center; gap: var(--space-md); margin-bottom: var(--space-sm);
        }
        .chart-bar .bar-label {
            min-width: 120px; font-size: 0.85rem; color: var(--text-secondary); text-align: right;
        }
        .chart-bar .bar-track {
            flex: 1; height: 28px; background: var(--surface-light); border-radius: var(--radius-full); overflow: hidden;
        }
        .chart-bar .bar-fill {
            height: 100%; border-radius: var(--radius-full); display: flex; align-items: center; justify-content: flex-end; padding-right: 8px;
            font-size: 0.75rem; font-weight: 700; color: white; transition: width 1s ease;
        }
    </style>
</head>
<body>
    <div class="page-wrapper">
        <jsp:include page="/WEB-INF/views/common/sidebar.jsp">
            <jsp:param name="page" value="reports"/>
        </jsp:include>

        <main class="main-content animate-fade-in">
            <div class="page-header">
                <h1>&#128202; Reports & Analytics</h1>
                <p>Comprehensive reports on library operations.</p>
            </div>

            <!-- Overview Stats -->
            <div class="stats-grid">
                <div class="stat-card primary">
                    <div class="stat-icon">&#128214;</div>
                    <div class="stat-info">
                        <h4>${issueReport.totalBooks}</h4>
                        <p>Total Books</p>
                    </div>
                </div>
                <div class="stat-card success">
                    <div class="stat-icon">&#9989;</div>
                    <div class="stat-info">
                        <h4>${issueReport.availableBooks}</h4>
                        <p>Available</p>
                    </div>
                </div>
                <div class="stat-card warning">
                    <div class="stat-icon">&#128228;</div>
                    <div class="stat-info">
                        <h4>${issueReport.activeIssues}</h4>
                        <p>Currently Issued</p>
                    </div>
                </div>
                <div class="stat-card danger">
                    <div class="stat-icon">&#9888;</div>
                    <div class="stat-info">
                        <h4>${issueReport.overdueBooks}</h4>
                        <p>Overdue</p>
                    </div>
                </div>
            </div>

            <div style="display:grid;grid-template-columns:1fr 1fr;gap:var(--space-lg);">
                <!-- Genre Distribution Chart -->
                <div class="card">
                    <div class="card-header"><h3>&#128218; Books by Genre</h3></div>
                    <div class="card-body">
                        <c:forEach var="genre" items="${genreDistribution}">
                            <div class="chart-bar">
                                <span class="bar-label">${genre[0]}</span>
                                <div class="bar-track">
                                    <div class="bar-fill" style="width:${genre[1] * 10 > 100 ? 100 : genre[1] * 10}%;background:linear-gradient(90deg,var(--primary),var(--secondary));">
                                        ${genre[1]}
                                    </div>
                                </div>
                            </div>
                        </c:forEach>
                    </div>
                </div>

                <!-- Most Issued Books -->
                <div class="card">
                    <div class="card-header"><h3>&#11088; Most Issued Books</h3></div>
                    <div class="card-body">
                        <c:forEach var="book" items="${mostIssued}" varStatus="idx">
                            <div class="chart-bar">
                                <span class="bar-label">${book[1]}</span>
                                <div class="bar-track">
                                    <div class="bar-fill" style="width:${book[3] * 20 > 100 ? 100 : book[3] * 20}%;background:linear-gradient(90deg,var(--success),#059669);">
                                        ${book[3]} issues
                                    </div>
                                </div>
                            </div>
                        </c:forEach>
                    </div>
                </div>
            </div>

            <!-- Overdue Books -->
            <div class="card mt-3">
                <div class="card-header">
                    <h3>&#9888; Overdue Books</h3>
                    <span class="badge badge-danger">${overdueReport.overdueCount} overdue</span>
                </div>
                <div class="table-container">
                    <table>
                        <thead>
                            <tr><th>Book</th><th>User</th><th>Due Date</th><th>Days Overdue</th></tr>
                        </thead>
                        <tbody>
                            <c:forEach var="issue" items="${overdueReport.overdueIssues}">
                                <tr>
                                    <td><strong>${issue.bookTitle}</strong></td>
                                    <td>${issue.userName}</td>
                                    <td class="text-danger">${issue.dueDate}</td>
                                    <td><span class="badge badge-danger">Overdue</span></td>
                                </tr>
                            </c:forEach>
                            <c:if test="${empty overdueReport.overdueIssues}">
                                <tr><td colspan="4" class="text-center text-muted" style="padding:2rem;">&#10003; No overdue books. Great!</td></tr>
                            </c:if>
                        </tbody>
                    </table>
                </div>
            </div>
        </main>
    </div>
    <script src="${pageContext.request.contextPath}/js/ui.js"></script>
</body>
</html>
