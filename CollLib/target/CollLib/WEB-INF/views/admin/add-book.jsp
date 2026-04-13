<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${not empty book.bookId ? 'Edit Book' : 'Add Book'} - CollLib Admin</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css">
</head>
<body>
    <div class="page-wrapper">
        <jsp:include page="/WEB-INF/views/common/sidebar.jsp">
            <jsp:param name="page" value="add-book"/>
        </jsp:include>

        <main class="main-content animate-fade-in">
            <div class="page-header">
                <h1>&#10133; Add New Book</h1>
                <p>Fill in the details below to add a new book to the catalog.</p>
            </div>

            <!-- Validation Errors -->
            <c:if test="${not empty errors}">
                <ul class="error-list animate-slide-down">
                    <c:forEach var="err" items="${errors}">
                        <li>${err}</li>
                    </c:forEach>
                </ul>
            </c:if>

            <div class="card">
                <form action="${pageContext.request.contextPath}/books/add" method="POST" id="addBookForm">
                    <div class="form-row">
                        <div class="form-group" style="flex:2;">
                            <label class="form-label" for="title">Book Title *</label>
                            <input type="text" id="title" name="title" class="form-control" 
                                   placeholder="Enter book title" required value="${book.title}">
                        </div>
                        <div class="form-group" style="flex:1;">
                            <label class="form-label" for="isbn">ISBN *</label>
                            <input type="text" id="isbn" name="isbn" class="form-control" 
                                   placeholder="e.g., 9780132350884" required value="${book.isbn}">
                            <div class="form-text">10 or 13 digit ISBN number.</div>
                        </div>
                    </div>

                    <div class="form-row">
                        <div class="form-group">
                            <label class="form-label" for="author">Author *</label>
                            <input type="text" id="author" name="author" class="form-control" 
                                   placeholder="Author name" required value="${book.author}">
                        </div>
                        <div class="form-group">
                            <label class="form-label" for="publisher">Publisher</label>
                            <input type="text" id="publisher" name="publisher" class="form-control" 
                                   placeholder="Publisher name" value="${book.publisher}">
                        </div>
                    </div>

                    <div class="form-row">
                        <div class="form-group">
                            <label class="form-label" for="genreId">Genre *</label>
                            <select id="genreId" name="genreId" class="form-control" required>
                                <option value="">Select Genre</option>
                                <c:forEach var="genre" items="${genres}">
                                    <option value="${genre.genreId}" ${book.genreId == genre.genreId ? 'selected' : ''}>
                                        ${genre.genreName}
                                    </option>
                                </c:forEach>
                            </select>
                        </div>
                        <div class="form-group">
                            <label class="form-label" for="publishedDate">Published Date</label>
                            <input type="date" id="publishedDate" name="publishedDate" class="form-control" 
                                   value="${book.publishedDate}">
                        </div>
                    </div>

                    <div class="form-row">
                        <div class="form-group">
                            <label class="form-label" for="totalCopies">Total Copies *</label>
                            <input type="number" id="totalCopies" name="totalCopies" class="form-control" 
                                   min="1" required value="${not empty book.totalCopies ? book.totalCopies : 1}">
                        </div>
                        <div class="form-group">
                            <label class="form-label" for="rackNumber">Rack Number *</label>
                            <input type="number" id="rackNumber" name="rackNumber" class="form-control" 
                                   min="0" required value="${not empty book.rackNumber ? book.rackNumber : 1}">
                        </div>
                    </div>

                    <div class="form-group">
                        <label class="form-label" for="description">Description</label>
                        <textarea id="description" name="description" class="form-control" rows="4" 
                                  placeholder="Brief description of the book...">${book.description}</textarea>
                    </div>

                    <div class="d-flex gap-2 justify-between">
                        <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">
                            Cancel
                        </a>
                        <button type="submit" class="btn btn-primary btn-lg">
                            &#10133; Add Book
                        </button>
                    </div>
                </form>
            </div>
        </main>
    </div>

    <script src="${pageContext.request.contextPath}/js/validation.js"></script>
    <script src="${pageContext.request.contextPath}/js/ui.js"></script>
</body>
</html>
