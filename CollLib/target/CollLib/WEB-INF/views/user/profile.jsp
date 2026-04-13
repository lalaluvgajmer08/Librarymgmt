<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Profile - CollLib</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css">
</head>
<body>
    <div class="page-wrapper">
        <jsp:include page="/WEB-INF/views/common/sidebar.jsp">
            <jsp:param name="page" value="profile"/>
        </jsp:include>

        <main class="main-content animate-fade-in">
            <div class="page-header">
                <h1>&#128100; My Profile</h1>
                <p>View and update your personal information.</p>
            </div>

            <div style="display:grid;grid-template-columns:1fr 1fr;gap:var(--space-lg);">
                <!-- Profile Info Card -->
                <div class="card">
                    <div class="card-header"><h3>Personal Information</h3></div>
                    <form action="${pageContext.request.contextPath}/user/profile" method="POST">
                        <div class="form-group">
                            <label class="form-label">Full Name</label>
                            <input type="text" name="fullName" class="form-control" value="${user.fullName}" required>
                        </div>
                        <div class="form-group">
                            <label class="form-label">Email</label>
                            <input type="email" name="email" class="form-control" value="${user.email}" required>
                        </div>
                        <div class="form-group">
                            <label class="form-label">Phone</label>
                            <input type="tel" name="phone" class="form-control" value="${user.phone}" required>
                        </div>
                        <div class="form-group">
                            <label class="form-label">Date of Birth</label>
                            <input type="date" name="dateOfBirth" class="form-control">
                        </div>
                        <div class="form-group">
                            <label class="form-label">Address</label>
                            <input type="text" name="address" class="form-control" value="${user.address}">
                        </div>
                        <button type="submit" class="btn btn-primary">&#10004; Save Changes</button>
                    </form>
                </div>

                <!-- Change Password / Academic Info -->
                <div>
                    <!-- Academic Info -->
                    <div class="card mb-3">
                        <div class="card-header"><h3>Academic Information</h3></div>
                        <c:if test="${not empty user.academicInfo}">
                            <div style="display:grid;grid-template-columns:1fr 1fr;gap:var(--space-md);">
                                <div>
                                    <div class="form-label">Student ID</div>
                                    <p style="font-weight:600;font-family:monospace;">${user.academicInfo.studentId}</p>
                                </div>
                                <div>
                                    <div class="form-label">Course</div>
                                    <p style="font-weight:600;">${user.academicInfo.courseEnrolled}</p>
                                </div>
                                <div>
                                    <div class="form-label">Level</div>
                                    <p style="font-weight:600;">${user.academicInfo.level}</p>
                                </div>
                                <div>
                                    <div class="form-label">Year</div>
                                    <p style="font-weight:600;">${user.academicInfo.year}</p>
                                </div>
                            </div>
                        </c:if>
                    </div>

                    <!-- Change Password -->
                    <div class="card">
                        <div class="card-header"><h3>&#128274; Change Password</h3></div>
                        <form action="${pageContext.request.contextPath}/user/change-password" method="POST">
                            <div class="form-group">
                                <label class="form-label">Current Password</label>
                                <input type="password" name="currentPassword" class="form-control" required>
                            </div>
                            <div class="form-group">
                                <label class="form-label">New Password</label>
                                <input type="password" name="newPassword" class="form-control" required minlength="8">
                                <div class="form-text">Min 8 chars, 1 uppercase, 1 lowercase, 1 digit, 1 special char.</div>
                            </div>
                            <div class="form-group">
                                <label class="form-label">Confirm New Password</label>
                                <input type="password" name="confirmPassword" class="form-control" required>
                            </div>
                            <button type="submit" class="btn btn-warning">&#128274; Change Password</button>
                        </form>
                    </div>
                </div>
            </div>
        </main>
    </div>
    <script src="${pageContext.request.contextPath}/js/ui.js"></script>
</body>
</html>
