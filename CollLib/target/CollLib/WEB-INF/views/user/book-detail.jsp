<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${book.title} - CollLib</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css">
</head>
<body>
    <div class="page-wrapper">
        <jsp:include page="/WEB-INF/views/common/sidebar.jsp">
            <jsp:param name="page" value="search"/>
        </jsp:include>

        <main class="main-content animate-fade-in">
            <a href="${pageContext.request.contextPath}/books/search" class="btn btn-ghost mb-3" style="color:var(--text-muted);">
                &#8592; Back to catalog
            </a>

            <div style="display:grid;grid-template-columns:300px 1fr;gap:var(--space-2xl);">
                <!-- Book Cover -->
                <div>
                    <div class="card" style="height:400px;display:flex;align-items:center;justify-content:center;font-size:6rem;color:var(--text-dimmed);background:linear-gradient(135deg,var(--surface),var(--surface-light));">
                        &#128214;
                    </div>
                    <!-- Action Buttons -->
                    <div style="display:flex;flex-direction:column;gap:var(--space-sm);margin-top:var(--space-lg);">
                        <c:if test="${book.availableCopies > 0}">
                            <form action="${pageContext.request.contextPath}/user/request-book" method="POST">
                                <input type="hidden" name="bookId" value="${book.bookId}">
                                <button type="submit" class="btn btn-primary btn-block btn-lg">
                                    &#128228; Request This Book
                                </button>
                            </form>
                        </c:if>
                        <form action="${pageContext.request.contextPath}/wishlist/add" method="POST">
                            <input type="hidden" name="bookId" value="${book.bookId}">
                            <button type="submit" class="btn btn-secondary btn-block">
                                &#10084; Add to Wishlist
                            </button>
                        </form>
                    </div>
                </div>

                <!-- Book Details -->
                <div>
                    <span class="badge badge-primary mb-2">${book.genreName}</span>
                    <h1 style="font-size:2rem;margin-bottom:var(--space-sm);">${book.title}</h1>
                    <p style="font-size:1.1rem;color:var(--text-muted);margin-bottom:var(--space-xl);">
                        by <strong style="color:var(--text-secondary);">${book.author}</strong>
                    </p>

                    <!-- Book Info Grid -->
                    <div class="card mb-3">
                        <div style="display:grid;grid-template-columns:repeat(3,1fr);gap:var(--space-lg);">
                            <div>
                                <div class="form-label">ISBN</div>
                                <p style="font-weight:600;font-family:monospace;margin:0;">${book.isbn}</p>
                            </div>
                            <div>
                                <div class="form-label">Publisher</div>
                                <p style="font-weight:600;margin:0;">${not empty book.publisher ? book.publisher : 'N/A'}</p>
                            </div>
                            <div>
                                <div class="form-label">Published</div>
                                <p style="font-weight:600;margin:0;">${not empty book.publishedDate ? book.publishedDate : 'N/A'}</p>
                            </div>
                            <div>
                                <div class="form-label">Rack Number</div>
                                <p style="font-weight:600;margin:0;">Rack #${book.rackNumber}</p>
                            </div>
                            <div>
                                <div class="form-label">Total Copies</div>
                                <p style="font-weight:600;margin:0;">${book.totalCopies}</p>
                            </div>
                            <div>
                                <div class="form-label">Available</div>
                                <p style="font-weight:700;margin:0;" class="${book.availableCopies > 0 ? 'text-success' : 'text-danger'}">
                                    ${book.availableCopies} / ${book.totalCopies}
                                </p>
                            </div>
                        </div>
                    </div>

                    <!-- Description -->
                    <c:if test="${not empty book.description}">
                        <div class="card">
                            <h4 style="margin-bottom:var(--space-md);">&#128196; Description</h4>
                            <p style="line-height:1.8;">${book.description}</p>
                        </div>
                    </c:if>
                </div>
            </div>
        </main>
    </div>
    <script src="${pageContext.request.contextPath}/js/ui.js"></script>
</body>
</html>
