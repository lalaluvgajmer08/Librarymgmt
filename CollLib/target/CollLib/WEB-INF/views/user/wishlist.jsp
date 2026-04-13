<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Wishlist - CollLib</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css">
</head>
<body>
    <div class="page-wrapper">
        <jsp:include page="/WEB-INF/views/common/sidebar.jsp">
            <jsp:param name="page" value="wishlist"/>
        </jsp:include>

        <main class="main-content animate-fade-in">
            <div class="page-header">
                <h1>&#10084; My Wishlist</h1>
                <p>Books you've saved for later.</p>
            </div>

            <c:choose>
                <c:when test="${not empty wishlist}">
                    <div class="card">
                        <div class="table-container">
                            <table>
                                <thead><tr><th>Book</th><th>Author</th><th>ISBN</th><th>Available?</th><th>Added</th><th>Actions</th></tr></thead>
                                <tbody>
                                    <c:forEach var="wl" items="${wishlist}">
                                        <tr>
                                            <td><a href="${pageContext.request.contextPath}/books/${wl.bookId}"><strong>${wl.bookTitle}</strong></a></td>
                                            <td>${wl.bookAuthor}</td>
                                            <td style="font-family:monospace;font-size:0.8rem;">${wl.bookIsbn}</td>
                                            <td><span class="badge ${wl.bookAvailable ? 'badge-success' : 'badge-danger'}">${wl.bookAvailable ? 'Yes' : 'No'}</span></td>
                                            <td style="font-size:0.8rem;color:var(--text-muted);">${wl.addedAt}</td>
                                            <td>
                                                <div class="d-flex gap-1">
                                                    <c:if test="${wl.bookAvailable}">
                                                        <form action="${pageContext.request.contextPath}/user/request-book" method="POST" style="display:inline;">
                                                            <input type="hidden" name="bookId" value="${wl.bookId}">
                                                            <button type="submit" class="btn btn-success btn-sm">&#128228; Request</button>
                                                        </form>
                                                    </c:if>
                                                    <form action="${pageContext.request.contextPath}/wishlist/remove" method="POST" style="display:inline;">
                                                        <input type="hidden" name="bookId" value="${wl.bookId}">
                                                        <button type="submit" class="btn btn-ghost btn-sm text-danger">&#128465; Remove</button>
                                                    </form>
                                                </div>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="empty-state">
                        <div class="empty-icon">&#10084;</div>
                        <h3>Wishlist is empty</h3>
                        <p>Browse books and add your favorites!</p>
                        <a href="${pageContext.request.contextPath}/books/search" class="btn btn-primary mt-2">Browse Books</a>
                    </div>
                </c:otherwise>
            </c:choose>
        </main>
    </div>
    <script src="${pageContext.request.contextPath}/js/ui.js"></script>
</body>
</html>
