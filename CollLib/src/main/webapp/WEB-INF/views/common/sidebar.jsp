<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    // Get flash message if available
    String flashMessage = (String) session.getAttribute("flashMessage");
    String flashType = (String) session.getAttribute("flashType");
    if (flashMessage != null) {
        session.removeAttribute("flashMessage");
        session.removeAttribute("flashType");
    }
%>
<!-- ═══ Sidebar Navigation ═══ -->
<aside class="sidebar" id="sidebar">
    <div class="sidebar-logo">
        <div class="logo-icon">&#128218;</div>
        <h2>CollLib</h2>
    </div>

    <nav class="sidebar-nav">
        <c:choose>
            <c:when test="${sessionScope.userRole == 'ADMIN'}">
                <!-- Admin Navigation -->
                <div class="sidebar-section">
                    <div class="sidebar-section-title">Main</div>
                </div>
                <a href="${pageContext.request.contextPath}/admin/dashboard" 
                   class="nav-item ${param.page == 'dashboard' ? 'active' : ''}">
                    <span class="nav-icon">&#127968;</span>
                    Dashboard
                </a>

                <div class="sidebar-section">
                    <div class="sidebar-section-title">Book Management</div>
                </div>
                <a href="${pageContext.request.contextPath}/books" 
                   class="nav-item ${param.page == 'books' ? 'active' : ''}">
                    <span class="nav-icon">&#128214;</span>
                    Manage Books
                </a>
                <a href="${pageContext.request.contextPath}/books/add" 
                   class="nav-item ${param.page == 'add-book' ? 'active' : ''}">
                    <span class="nav-icon">&#10133;</span>
                    Add Book
                </a>
                <a href="${pageContext.request.contextPath}/admin/issue-book" 
                   class="nav-item ${param.page == 'issues' ? 'active' : ''}">
                    <span class="nav-icon">&#128228;</span>
                    Issue / Return
                </a>

                <div class="sidebar-section">
                    <div class="sidebar-section-title">Users</div>
                </div>
                <a href="${pageContext.request.contextPath}/admin/users" 
                   class="nav-item ${param.page == 'users' ? 'active' : ''}">
                    <span class="nav-icon">&#128101;</span>
                    Manage Users
                </a>
                <a href="${pageContext.request.contextPath}/admin/users?filter=pending" 
                   class="nav-item ${param.page == 'approvals' ? 'active' : ''}">
                    <span class="nav-icon">&#9203;</span>
                    Approvals
                </a>

                <div class="sidebar-section">
                    <div class="sidebar-section-title">Analytics</div>
                </div>
                <a href="${pageContext.request.contextPath}/admin/reports" 
                   class="nav-item ${param.page == 'reports' ? 'active' : ''}">
                    <span class="nav-icon">&#128202;</span>
                    Reports
                </a>
            </c:when>

            <c:otherwise>
                <!-- User Navigation -->
                <div class="sidebar-section">
                    <div class="sidebar-section-title">Main</div>
                </div>
                <a href="${pageContext.request.contextPath}/user/dashboard" 
                   class="nav-item ${param.page == 'dashboard' ? 'active' : ''}">
                    <span class="nav-icon">&#127968;</span>
                    Dashboard
                </a>

                <div class="sidebar-section">
                    <div class="sidebar-section-title">Library</div>
                </div>
                <a href="${pageContext.request.contextPath}/books/search" 
                   class="nav-item ${param.page == 'search' ? 'active' : ''}">
                    <span class="nav-icon">&#128269;</span>
                    Browse Books
                </a>
                <a href="${pageContext.request.contextPath}/user/my-books" 
                   class="nav-item ${param.page == 'my-books' ? 'active' : ''}">
                    <span class="nav-icon">&#128218;</span>
                    My Books
                </a>
                <a href="${pageContext.request.contextPath}/wishlist" 
                   class="nav-item ${param.page == 'wishlist' ? 'active' : ''}">
                    <span class="nav-icon">&#10084;</span>
                    Wishlist
                </a>

                <div class="sidebar-section">
                    <div class="sidebar-section-title">Account</div>
                </div>
                <a href="${pageContext.request.contextPath}/user/profile" 
                   class="nav-item ${param.page == 'profile' ? 'active' : ''}">
                    <span class="nav-icon">&#128100;</span>
                    My Profile
                </a>
            </c:otherwise>
        </c:choose>

        <!-- Common Links -->
        <div class="sidebar-section">
            <div class="sidebar-section-title">Other</div>
        </div>
        <a href="${pageContext.request.contextPath}/about.jsp" class="nav-item">
            <span class="nav-icon">&#8505;</span>
            About
        </a>
        <a href="${pageContext.request.contextPath}/contact.jsp" class="nav-item">
            <span class="nav-icon">&#9993;</span>
            Contact
        </a>
        <a href="${pageContext.request.contextPath}/auth/logout" class="nav-item" style="color: var(--danger);">
            <span class="nav-icon">&#128682;</span>
            Logout
        </a>
    </nav>
</aside>

<!-- Sidebar overlay for mobile -->
<div class="sidebar-overlay" id="sidebarOverlay" onclick="toggleSidebar()"></div>

<!-- ═══ Top Navbar ═══ -->
<header class="navbar">
    <button class="hamburger" id="hamburgerBtn" onclick="toggleSidebar()" type="button">
        &#9776;
    </button>

    <form class="navbar-search" action="${pageContext.request.contextPath}/books/search" method="GET">
        <span class="search-icon">&#128269;</span>
        <input type="text" name="q" placeholder="Search books by title, author, or ISBN..." 
               value="${searchQuery}" autocomplete="off">
    </form>

    <div class="navbar-user">
        <span class="user-name">${sessionScope.loggedInUser.fullName}</span>
        <div class="user-avatar">
            ${sessionScope.loggedInUser.fullName.substring(0, 1)}
        </div>
    </div>
</header>

<!-- Flash Message -->
<c:if test="${not empty flashMessage}">
    <script>
        // Will be shown by the page after load
        window.__flashMessage = '<%= flashMessage != null ? flashMessage.replace("'", "\\'") : "" %>';
        window.__flashType = '<%= flashType != null ? flashType : "info" %>';
    </script>
</c:if>
<% if (flashMessage != null) { %>
<div class="alert alert-<%= flashType %> animate-slide-down" 
     style="position:fixed;top:70px;right:20px;z-index:1000;max-width:400px;" id="flashAlert">
    <%= flashMessage %>
    <button class="alert-dismiss" onclick="this.parentElement.remove()">&times;</button>
</div>
<script>setTimeout(function(){ var el=document.getElementById('flashAlert'); if(el) el.remove(); }, 5000);</script>
<% } %>
