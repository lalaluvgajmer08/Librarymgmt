<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Manage Users - CollLib Admin</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css">
</head>
<body>
    <div class="page-wrapper">
        <jsp:include page="/WEB-INF/views/common/sidebar.jsp">
            <jsp:param name="page" value="${filter == 'pending' ? 'approvals' : 'users'}"/>
        </jsp:include>

        <main class="main-content animate-fade-in">
            <div class="page-header">
                <h1>&#128101; ${filter == 'pending' ? 'Pending Approvals' : 'Manage Users'}</h1>
                <p>${filter == 'pending' ? 'Review and approve new user registrations.' : 'View and manage all registered users.'}</p>
            </div>

            <!-- Filter Tabs -->
            <div class="card mb-3" style="display:flex;gap:var(--space-sm);padding:var(--space-md);">
                <a href="${pageContext.request.contextPath}/admin/users" 
                   class="btn btn-sm ${empty filter ? 'btn-primary' : 'btn-secondary'}">All Users</a>
                <a href="${pageContext.request.contextPath}/admin/users?filter=pending" 
                   class="btn btn-sm ${filter == 'pending' ? 'btn-primary' : 'btn-secondary'}">Pending</a>
            </div>

            <!-- Users Table -->
            <div class="card">
                <div class="table-container">
                    <table>
                        <thead>
                            <tr>
                                <th>Name</th>
                                <th>Email</th>
                                <th>Phone</th>
                                <th>Role</th>
                                <th>Status</th>
                                <th>Joined</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="user" items="${users}">
                                <tr>
                                    <td>
                                        <div class="d-flex align-center gap-2">
                                            <div class="user-avatar" style="width:32px;height:32px;border-radius:50%;background:linear-gradient(135deg,var(--primary),var(--secondary));display:flex;align-items:center;justify-content:center;color:white;font-size:0.75rem;font-weight:700;flex-shrink:0;">
                                                ${user.fullName.substring(0,1)}
                                            </div>
                                            <strong>${user.fullName}</strong>
                                        </div>
                                    </td>
                                    <td>${user.email}</td>
                                    <td>${user.phone}</td>
                                    <td>
                                        <span class="badge ${user.role == 'ADMIN' ? 'badge-secondary' : 'badge-primary'}">
                                            ${user.role}
                                        </span>
                                    </td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${user.status == 'APPROVED'}"><span class="badge badge-success">Approved</span></c:when>
                                            <c:when test="${user.status == 'PENDING'}"><span class="badge badge-warning">Pending</span></c:when>
                                            <c:when test="${user.status == 'REJECTED'}"><span class="badge badge-danger">Rejected</span></c:when>
                                        </c:choose>
                                    </td>
                                    <td style="font-size:0.8rem;color:var(--text-muted);">${user.createdAt}</td>
                                    <td>
                                        <div class="d-flex gap-1">
                                            <c:if test="${user.status == 'PENDING'}">
                                                <form action="${pageContext.request.contextPath}/admin/users/approve" method="POST" style="display:inline;">
                                                    <input type="hidden" name="userId" value="${user.userId}">
                                                    <button type="submit" class="btn btn-success btn-sm">&#10003; Approve</button>
                                                </form>
                                                <form action="${pageContext.request.contextPath}/admin/users/reject" method="POST" style="display:inline;">
                                                    <input type="hidden" name="userId" value="${user.userId}">
                                                    <button type="submit" class="btn btn-danger btn-sm">&#10007; Reject</button>
                                                </form>
                                            </c:if>
                                            <c:if test="${user.role != 'ADMIN'}">
                                                <form action="${pageContext.request.contextPath}/admin/users/delete" method="POST" style="display:inline;" onsubmit="return confirm('Delete this user?');">
                                                    <input type="hidden" name="userId" value="${user.userId}">
                                                    <button type="submit" class="btn btn-ghost btn-sm text-danger">&#128465;</button>
                                                </form>
                                            </c:if>
                                        </div>
                                    </td>
                                </tr>
                            </c:forEach>
                            <c:if test="${empty users}">
                                <tr><td colspan="7">
                                    <div class="empty-state">
                                        <div class="empty-icon">&#128101;</div>
                                        <h3>No users found</h3>
                                    </div>
                                </td></tr>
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
