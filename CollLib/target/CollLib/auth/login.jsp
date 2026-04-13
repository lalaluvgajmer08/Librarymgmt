<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="description" content="Sign in to CollLib Library Management System">
    <title>Sign In - CollLib</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/auth.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css">
</head>
<body>
    <div class="auth-wrapper">
        <!-- Left Panel: Branding & Illustration -->
        <div class="auth-illustration">
            <div class="brand">
                <div class="brand-icon">&#128218;</div>
                <h1>CollLib</h1>
                <p>Your all-in-one library management platform for educational institutions.</p>
            </div>
            <ul class="features-list">
                <li><span class="check">&#10003;</span> Browse & search thousands of books</li>
                <li><span class="check">&#10003;</span> Track your issued books & due dates</li>
                <li><span class="check">&#10003;</span> Create wishlists for future reading</li>
                <li><span class="check">&#10003;</span> Request books directly online</li>
                <li><span class="check">&#10003;</span> Secure & role-based access control</li>
            </ul>
        </div>

        <!-- Right Panel: Login Form -->
        <div class="auth-form-panel">
            <div class="auth-form-container">
                <h2>Welcome back</h2>
                <p class="auth-subtitle">Sign in to your CollLib account</p>

                <!-- Error Message -->
                <c:if test="${not empty error}">
                    <div class="alert alert-error animate-slide-down">
                        ${error}
                    </div>
                </c:if>

                <!-- Success Message (from registration redirect) -->
                <c:if test="${not empty sessionScope.flashMessage}">
                    <div class="alert alert-${sessionScope.flashType} animate-slide-down">
                        ${sessionScope.flashMessage}
                    </div>
                    <% session.removeAttribute("flashMessage"); session.removeAttribute("flashType"); %>
                </c:if>

                <form action="${pageContext.request.contextPath}/auth/login" method="POST" id="loginForm">
                    <div class="form-group">
                        <label class="form-label" for="email">Email Address</label>
                        <input type="email" id="email" name="email" class="form-control" 
                               placeholder="you@example.com" required
                               value="${not empty email ? email : rememberedEmail}">
                    </div>

                    <div class="form-group">
                        <label class="form-label" for="password">Password</label>
                        <div class="password-toggle">
                            <input type="password" id="password" name="password" class="form-control" 
                                   placeholder="Enter your password" required>
                            <button type="button" class="toggle-btn" onclick="togglePassword()">&#128065;</button>
                        </div>
                    </div>

                    <div class="auth-options">
                        <label>
                            <input type="checkbox" name="remember" ${not empty rememberedEmail ? 'checked' : ''}>
                            Remember me
                        </label>
                    </div>

                    <button type="submit" class="btn btn-primary auth-submit">
                        Sign In &#10132;
                    </button>
                </form>

                <div class="auth-footer">
                    Don't have an account? 
                    <a href="${pageContext.request.contextPath}/auth/register">Create one now</a>
                </div>
            </div>
        </div>
    </div>

    <script src="${pageContext.request.contextPath}/js/validation.js"></script>
    <script>
        function togglePassword() {
            var passField = document.getElementById('password');
            passField.type = passField.type === 'password' ? 'text' : 'password';
        }
    </script>
</body>
</html>
