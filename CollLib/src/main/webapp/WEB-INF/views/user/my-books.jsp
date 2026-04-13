<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Books - CollLib</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css">
</head>
<body>
    <div class="page-wrapper">
        <jsp:include page="/WEB-INF/views/common/sidebar.jsp">
            <jsp:param name="page" value="my-books"/>
        </jsp:include>

        <main class="main-content animate-fade-in">
            <div class="page-header">
                <h1>&#128218; My Books</h1>
                <p>Track your currently borrowed and previously returned books.</p>
            </div>

            <!-- Active Issues -->
            <div class="card mb-3">
                <div class="card-header"><h3>&#128214; Currently Borrowed</h3></div>
                <c:choose>
                    <c:when test="${not empty activeIssues}">
                        <div class="table-container">
                            <table>
                                <thead><tr><th>Book</th><th>Issue Date</th><th>Due Date</th><th>Status</th></tr></thead>
                                <tbody>
                                    <c:forEach var="issue" items="${activeIssues}">
                                        <tr>
                                            <td><strong>${issue.bookTitle}</strong></td>
                                            <td>${issue.issueDate}</td>
                                            <td class="${issue.overdue ? 'text-danger' : ''}">${issue.dueDate}</td>
                                            <td>
                                                <c:choose>
                                                    <c:when test="${issue.overdue}"><span class="badge badge-danger">Overdue!</span></c:when>
                                                    <c:otherwise><span class="badge badge-info">Issued</span></c:otherwise>
                                                </c:choose>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="empty-state" style="padding:var(--space-xl);">
                            <p class="text-muted">No books currently borrowed.</p>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>

            <!-- All History -->
            <div class="card">
                <div class="card-header"><h3>&#128203; Borrowing History</h3></div>
                <c:choose>
                    <c:when test="${not empty allIssues}">
                        <div class="table-container">
                            <table>
                                <thead><tr><th>Book</th><th>Issue Date</th><th>Due Date</th><th>Return Date</th><th>Fine</th><th>Status</th></tr></thead>
                                <tbody>
                                    <c:forEach var="issue" items="${allIssues}">
                                        <tr>
                                            <td><strong>${issue.bookTitle}</strong></td>
                                            <td>${issue.issueDate}</td>
                                            <td>${issue.dueDate}</td>
                                            <td>${not empty issue.returnDate ? issue.returnDate : '-'}</td>
                                            <td>${issue.fineAmount > 0 ? 'Rs.'.concat(issue.fineAmount) : '-'}</td>
                                            <td>
                                                <c:choose>
                                                    <c:when test="${issue.status == 'RETURNED'}"><span class="badge badge-success">Returned</span></c:when>
                                                    <c:when test="${issue.status == 'ISSUED'}"><span class="badge badge-info">Issued</span></c:when>
                                                </c:choose>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="empty-state" style="padding:var(--space-xl);">
                            <p class="text-muted">No borrowing history yet.</p>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </main>
    </div>
    <script src="${pageContext.request.contextPath}/js/ui.js"></script>
</body>
</html>
