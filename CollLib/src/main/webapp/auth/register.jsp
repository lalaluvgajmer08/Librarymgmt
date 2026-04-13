<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="description" content="Create your CollLib account to access the Library Management System">
    <title>Register - CollLib</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/auth.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css">
</head>
<body>
    <div class="auth-wrapper">
        <!-- Left Panel -->
        <div class="auth-illustration">
            <div class="brand">
                <div class="brand-icon">&#128218;</div>
                <h1>CollLib</h1>
                <p>Join our digital library community today.</p>
            </div>
            <ul class="features-list">
                <li><span class="check">&#10003;</span> Free registration for all students</li>
                <li><span class="check">&#10003;</span> Admin approval within 24 hours</li>
                <li><span class="check">&#10003;</span> Access to entire book catalog</li>
                <li><span class="check">&#10003;</span> Personal reading dashboard</li>
            </ul>
        </div>

        <!-- Right Panel: Registration Form -->
        <div class="auth-form-panel" style="max-width: 650px; overflow-y: auto;">
            <div class="auth-form-container" style="max-width: 520px;">
                <h2>Create Account</h2>
                <p class="auth-subtitle">Fill in your details to register. Your account will need admin approval.</p>

                <!-- Error Messages -->
                <c:if test="${not empty error}">
                    <div class="alert alert-error animate-slide-down">${error}</div>
                </c:if>

                <c:if test="${not empty errors}">
                    <ul class="error-list animate-slide-down">
                        <c:forEach var="err" items="${errors}">
                            <li>${err}</li>
                        </c:forEach>
                    </ul>
                </c:if>

                <form action="${pageContext.request.contextPath}/auth/register" method="POST" id="registerForm">

                    <!-- Personal Information -->
                    <div class="form-section-title">Personal Information</div>

                    <div class="form-group">
                        <label class="form-label" for="fullName">Full Name *</label>
                        <input type="text" id="fullName" name="fullName" class="form-control" 
                               placeholder="Enter your full name" required
                               value="${fullName}" pattern="[a-zA-Z\s'-]+" 
                               title="Name should only contain letters">
                        <div class="form-text">Letters, spaces, hyphens, and apostrophes only.</div>
                    </div>

                    <div class="form-row">
                        <div class="form-group">
                            <label class="form-label" for="email">Email Address *</label>
                            <input type="email" id="email" name="email" class="form-control" 
                                   placeholder="you@example.com" required value="${email}">
                        </div>
                        <div class="form-group">
                            <label class="form-label" for="phone">Phone Number *</label>
                            <input type="tel" id="phone" name="phone" class="form-control" 
                                   placeholder="9800000000" required value="${phone}"
                                   pattern="[0-9]{10,15}" title="10-15 digit phone number">
                        </div>
                    </div>

                    <div class="form-row">
                        <div class="form-group">
                            <label class="form-label" for="dateOfBirth">Date of Birth</label>
                            <input type="date" id="dateOfBirth" name="dateOfBirth" class="form-control" 
                                   value="${dateOfBirth}">
                        </div>
                        <div class="form-group">
                            <label class="form-label" for="address">Address</label>
                            <input type="text" id="address" name="address" class="form-control" 
                                   placeholder="City, District" value="${address}">
                        </div>
                    </div>

                    <!-- Academic Information -->
                    <div class="form-section-title">Academic Information</div>

                    <div class="form-row">
                        <div class="form-group">
                            <label class="form-label" for="studentId">Student ID *</label>
                            <input type="text" id="studentId" name="studentId" class="form-control" 
                                   placeholder="e.g., 22085431" required value="${studentId}">
                        </div>
                        <div class="form-group">
                            <label class="form-label" for="courseEnrolled">Course *</label>
                            <select id="courseEnrolled" name="courseEnrolled" class="form-control" required>
                                <option value="">Select Course</option>
                                <option value="BSc (Hons) Computing" ${courseEnrolled == 'BSc (Hons) Computing' ? 'selected' : ''}>BSc (Hons) Computing</option>
                                <option value="BSc (Hons) IT" ${courseEnrolled == 'BSc (Hons) IT' ? 'selected' : ''}>BSc (Hons) IT</option>
                                <option value="BSc (Hons) Networking" ${courseEnrolled == 'BSc (Hons) Networking' ? 'selected' : ''}>BSc (Hons) Networking</option>
                                <option value="BBA" ${courseEnrolled == 'BBA' ? 'selected' : ''}>BBA</option>
                                <option value="MBA" ${courseEnrolled == 'MBA' ? 'selected' : ''}>MBA</option>
                            </select>
                        </div>
                    </div>

                    <div class="form-row">
                        <div class="form-group">
                            <label class="form-label" for="level">Level *</label>
                            <select id="level" name="level" class="form-control" required>
                                <option value="">Select Level</option>
                                <option value="Level 4" ${level == 'Level 4' ? 'selected' : ''}>Level 4</option>
                                <option value="Level 5" ${level == 'Level 5' ? 'selected' : ''}>Level 5</option>
                                <option value="Level 6" ${level == 'Level 6' ? 'selected' : ''}>Level 6</option>
                                <option value="Level 7" ${level == 'Level 7' ? 'selected' : ''}>Level 7</option>
                            </select>
                        </div>
                        <div class="form-group">
                            <label class="form-label" for="year">Year *</label>
                            <select id="year" name="year" class="form-control" required>
                                <option value="">Select Year</option>
                                <option value="1" ${year == '1' ? 'selected' : ''}>Year 1</option>
                                <option value="2" ${year == '2' ? 'selected' : ''}>Year 2</option>
                                <option value="3" ${year == '3' ? 'selected' : ''}>Year 3</option>
                            </select>
                        </div>
                    </div>

                    <!-- Password -->
                    <div class="form-section-title">Security</div>

                    <div class="form-group">
                        <label class="form-label" for="password">Password *</label>
                        <input type="password" id="password" name="password" class="form-control" 
                               placeholder="Create a strong password" required minlength="8">
                        <div class="form-text">Min 8 chars, 1 uppercase, 1 lowercase, 1 digit, 1 special char.</div>
                    </div>

                    <div class="form-group">
                        <label class="form-label" for="confirmPassword">Confirm Password *</label>
                        <input type="password" id="confirmPassword" name="confirmPassword" class="form-control" 
                               placeholder="Re-enter your password" required>
                    </div>

                    <button type="submit" class="btn btn-primary auth-submit">
                        Create Account &#10132;
                    </button>
                </form>

                <div class="auth-footer">
                    Already have an account? 
                    <a href="${pageContext.request.contextPath}/auth/login">Sign in</a>
                </div>
            </div>
        </div>
    </div>

    <script src="${pageContext.request.contextPath}/js/validation.js"></script>
</body>
</html>
