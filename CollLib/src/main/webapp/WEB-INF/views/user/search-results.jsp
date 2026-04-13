<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Search Books - CollLib</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css">
</head>
<body>
    <div class="page-wrapper">
        <jsp:include page="/WEB-INF/views/common/sidebar.jsp">
            <jsp:param name="page" value="search"/>
        </jsp:include>

        <main class="main-content animate-fade-in">
            <div class="page-header">
                <h1>&#128269; ${not empty searchQuery ? 'Search Results' : (not empty currentGenre ? currentGenre.genreName : 'Browse Books')}</h1>
                <p>
                    <c:choose>
                        <c:when test="${not empty searchQuery}">Showing results for "<strong>${searchQuery}</strong>"</c:when>
                        <c:when test="${not empty currentGenre}">Books in the ${currentGenre.genreName} category</c:when>
                        <c:otherwise>Explore our complete book catalog</c:otherwise>
                    </c:choose>
                    <c:if test="${not empty books}"> &mdash; ${books.size()} books found</c:if>
                </p>
            </div>

            <!-- Genre Filter -->
            <div class="card mb-3" style="display:flex;gap:var(--space-sm);flex-wrap:wrap;align-items:center;padding:var(--space-md);">
                <a href="${pageContext.request.contextPath}/books/search" 
                   class="btn btn-sm ${empty currentGenre && empty searchQuery ? 'btn-primary' : 'btn-secondary'}">All</a>
                <c:forEach var="genre" items="${genres}">
                    <a href="${pageContext.request.contextPath}/books/genre/${genre.genreId}" 
                       class="btn btn-sm ${currentGenre.genreId == genre.genreId ? 'btn-primary' : 'btn-secondary'}">
                        ${genre.genreName}
                    </a>
                </c:forEach>
            </div>

            <!-- Book Cards Grid -->
            <c:choose>
                <c:when test="${not empty books}">
                    <div class="books-grid">
                        <c:forEach var="book" items="${books}">
                            <a href="${pageContext.request.contextPath}/books/${book.bookId}" class="book-card">
                                <div class="book-card-cover">&#128214;</div>
                                <div class="book-card-body">
                                    <h4>${book.title}</h4>
                                    <div class="book-author">${book.author}</div>
                                    <div class="book-meta">
                                        <span class="book-genre">${book.genreName}</span>
                                        <span class="book-availability ${book.availableCopies > 0 ? 'available' : 'unavailable'}">
                                            ${book.availableCopies > 0 ? 'Available' : 'Unavailable'}
                                        </span>
                                    </div>
                                </div>
                            </a>
                        </c:forEach>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="empty-state">
                        <div class="empty-icon">&#128269;</div>
                        <h3>No books found</h3>
                        <p>Try a different search term or browse by genre.</p>
                    </div>
                </c:otherwise>
            </c:choose>
        </main>
    </div>
    <script src="${pageContext.request.contextPath}/js/ui.js"></script>
</body>
</html>
