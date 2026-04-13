<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Manage Books - CollLib Admin</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css">
</head>
<body>
    <div class="page-wrapper">
        <jsp:include page="/WEB-INF/views/common/sidebar.jsp">
            <jsp:param name="page" value="books"/>
        </jsp:include>

        <main class="main-content animate-fade-in">
            <div class="page-header d-flex justify-between align-center">
                <div>
                    <h1>&#128214; Manage Books</h1>
                    <p>View, edit, and manage your library's book catalog.</p>
                </div>
                <a href="${pageContext.request.contextPath}/books/add" class="btn btn-primary">
                    &#10133; Add New Book
                </a>
            </div>

            <!-- Genre Filter -->
            <div class="card mb-3" style="display:flex;gap:var(--space-sm);flex-wrap:wrap;align-items:center;">
                <span style="color:var(--text-muted);font-size:0.85rem;font-weight:600;">Filter by Genre:</span>
                <a href="${pageContext.request.contextPath}/books" 
                   class="btn btn-sm ${empty currentGenre ? 'btn-primary' : 'btn-secondary'}">All</a>
                <c:forEach var="genre" items="${genres}">
                    <a href="${pageContext.request.contextPath}/books/genre/${genre.genreId}" 
                       class="btn btn-sm ${currentGenre.genreId == genre.genreId ? 'btn-primary' : 'btn-secondary'}">
                        ${genre.genreName} (${genre.bookCount})
                    </a>
                </c:forEach>
            </div>

            <!-- Books Table -->
            <div class="card">
                <div class="table-container">
                    <table>
                        <thead>
                            <tr>
                                <th>Title</th>
                                <th>ISBN</th>
                                <th>Author</th>
                                <th>Genre</th>
                                <th>Rack</th>
                                <th>Copies</th>
                                <th>Available</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="book" items="${books}">
                                <tr>
                                    <td><strong>${book.title}</strong></td>
                                    <td style="font-family:monospace;font-size:0.8rem;">${book.isbn}</td>
                                    <td>${book.author}</td>
                                    <td><span class="badge badge-primary">${book.genreName}</span></td>
                                    <td class="text-center">${book.rackNumber}</td>
                                    <td class="text-center">${book.totalCopies}</td>
                                    <td class="text-center">
                                        <span class="${book.availableCopies > 0 ? 'text-success' : 'text-danger'}">
                                            ${book.availableCopies}
                                        </span>
                                    </td>
                                    <td>
                                        <div class="d-flex gap-1">
                                            <a href="${pageContext.request.contextPath}/books/${book.bookId}" 
                                               class="btn btn-ghost btn-sm" title="View">&#128065;</a>
                                            <a href="${pageContext.request.contextPath}/books/edit/${book.bookId}" 
                                               class="btn btn-ghost btn-sm" title="Edit">&#9998;</a>
                                            <form action="${pageContext.request.contextPath}/books/delete" method="POST" 
                                                  style="display:inline;" onsubmit="return confirm('Delete this book?');">
                                                <input type="hidden" name="bookId" value="${book.bookId}">
                                                <button type="submit" class="btn btn-ghost btn-sm text-danger" title="Delete">
                                                    &#128465;
                                                </button>
                                            </form>
                                        </div>
                                    </td>
                                </tr>
                            </c:forEach>
                            <c:if test="${empty books}">
                                <tr>
                                    <td colspan="8">
                                        <div class="empty-state">
                                            <div class="empty-icon">&#128214;</div>
                                            <h3>No books found</h3>
                                            <p>Start by adding your first book to the catalog.</p>
                                            <a href="${pageContext.request.contextPath}/books/add" class="btn btn-primary mt-2">
                                                &#10133; Add Book
                                            </a>
                                        </div>
                                    </td>
                                </tr>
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
