<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Book - CollLib Admin</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css">
</head>
<body>
    <div class="page-wrapper">
        <jsp:include page="/WEB-INF/views/common/sidebar.jsp">
            <jsp:param name="page" value="books"/>
        </jsp:include>

        <main class="main-content animate-fade-in">
            <div class="page-header">
                <h1>&#9998; Edit Book</h1>
                <p>Update book information below.</p>
            </div>

            <c:if test="${not empty errors}">
                <ul class="error-list animate-slide-down">
                    <c:forEach var="err" items="${errors}"><li>${err}</li></c:forEach>
                </ul>
            </c:if>

            <div class="card">
                <form action="${pageContext.request.contextPath}/books/edit" method="POST">
                    <input type="hidden" name="bookId" value="${book.bookId}">

                    <div class="form-row">
                        <div class="form-group" style="flex:2;">
                            <label class="form-label" for="title">Book Title *</label>
                            <input type="text" id="title" name="title" class="form-control" required value="${book.title}">
                        </div>
                        <div class="form-group" style="flex:1;">
                            <label class="form-label" for="isbn">ISBN *</label>
                            <input type="text" id="isbn" name="isbn" class="form-control" required value="${book.isbn}">
                        </div>
                    </div>

                    <div class="form-row">
                        <div class="form-group">
                            <label class="form-label" for="author">Author *</label>
                            <input type="text" id="author" name="author" class="form-control" required value="${book.author}">
                        </div>
                        <div class="form-group">
                            <label class="form-label" for="publisher">Publisher</label>
                            <input type="text" id="publisher" name="publisher" class="form-control" value="${book.publisher}">
                        </div>
                    </div>

                    <div class="form-row">
                        <div class="form-group">
                            <label class="form-label" for="genreId">Genre *</label>
                            <select id="genreId" name="genreId" class="form-control" required>
                                <c:forEach var="genre" items="${genres}">
                                    <option value="${genre.genreId}" ${book.genreId == genre.genreId ? 'selected' : ''}>${genre.genreName}</option>
                                </c:forEach>
                            </select>
                        </div>
                        <div class="form-group">
                            <label class="form-label" for="publishedDate">Published Date</label>
                            <input type="date" id="publishedDate" name="publishedDate" class="form-control">
                        </div>
                    </div>

                    <div class="form-row">
                        <div class="form-group">
                            <label class="form-label" for="totalCopies">Total Copies</label>
                            <input type="number" id="totalCopies" name="totalCopies" class="form-control" min="1" value="${book.totalCopies}">
                        </div>
                        <div class="form-group">
                            <label class="form-label" for="rackNumber">Rack Number</label>
                            <input type="number" id="rackNumber" name="rackNumber" class="form-control" min="0" value="${book.rackNumber}">
                        </div>
                    </div>

                    <div class="form-group">
                        <label class="form-label" for="description">Description</label>
                        <textarea id="description" name="description" class="form-control" rows="4">${book.description}</textarea>
                    </div>

                    <div class="d-flex gap-2 justify-between">
                        <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">Cancel</a>
                        <button type="submit" class="btn btn-primary btn-lg">&#10004; Save Changes</button>
                    </div>
                </form>
            </div>
        </main>
    </div>
    <script src="${pageContext.request.contextPath}/js/ui.js"></script>
</body>
</html>
