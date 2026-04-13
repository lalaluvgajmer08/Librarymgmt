<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Issue & Return Books - CollLib Admin</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css">
</head>
<body>
    <div class="page-wrapper">
        <jsp:include page="/WEB-INF/views/common/sidebar.jsp">
            <jsp:param name="page" value="issues"/>
        </jsp:include>

        <main class="main-content animate-fade-in">
            <div class="page-header">
                <h1>&#128228; Issue & Return Books</h1>
                <p>Issue books to users and process returns.</p>
            </div>

            <!-- Issue Book Form -->
            <div class="card mb-3">
                <div class="card-header">
                    <h3>&#10133; Issue a Book</h3>
                </div>
                <form action="${pageContext.request.contextPath}/admin/issue" method="POST">
                    <div class="form-row">
                        <div class="form-group">
                            <label class="form-label" for="bookId">Book ID</label>
                            <input type="number" id="bookId" name="bookId" class="form-control" required placeholder="Enter Book ID">
                        </div>
                        <div class="form-group">
                            <label class="form-label" for="userId">User ID</label>
                            <input type="number" id="userId" name="userId" class="form-control" required placeholder="Enter User ID">
                        </div>
                        <div class="form-group">
                            <label class="form-label" for="dueDate">Due Date</label>
                            <input type="date" id="dueDate" name="dueDate" class="form-control" required>
                        </div>
                        <div class="form-group" style="display:flex;align-items:flex-end;">
                            <button type="submit" class="btn btn-success btn-lg">&#128228; Issue Book</button>
                        </div>
                    </div>
                </form>
            </div>

            <!-- Current Issues -->
            <div class="card">
                <div class="card-header">
                    <h3>&#128203; All Issues</h3>
                </div>
                <div class="table-container">
                    <table>
                        <thead>
                            <tr>
                                <th>Issue ID</th>
                                <th>Book</th>
                                <th>User</th>
                                <th>Issued By</th>
                                <th>Issue Date</th>
                                <th>Due Date</th>
                                <th>Status</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="issue" items="${issues}">
                                <tr>
                                    <td>#${issue.issueId}</td>
                                    <td><strong>${issue.bookTitle}</strong></td>
                                    <td>${issue.userName}</td>
                                    <td>${issue.issuedByName}</td>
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
                                    <td>
                                        <c:if test="${issue.status == 'ISSUED'}">
                                            <form action="${pageContext.request.contextPath}/admin/return" method="POST" style="display:inline;">
                                                <input type="hidden" name="issueId" value="${issue.issueId}">
                                                <button type="submit" class="btn btn-success btn-sm" 
                                                        onclick="return confirm('Process return for this book?');">
                                                    &#10004; Return
                                                </button>
                                            </form>
                                        </c:if>
                                        <c:if test="${issue.status == 'RETURNED'}">
                                            <span class="text-muted" style="font-size:0.8rem;">
                                                Returned ${issue.returnDate}
                                                <c:if test="${issue.fineAmount > 0}">
                                                    | Fine: Rs.${issue.fineAmount}
                                                </c:if>
                                            </span>
                                        </c:if>
                                    </td>
                                </tr>
                            </c:forEach>
                            <c:if test="${empty issues}">
                                <tr><td colspan="8" class="text-center text-muted" style="padding:2rem;">No issues found.</td></tr>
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
