<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Access Denied | CollLib</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css">
</head>
<body style="display:flex;align-items:center;justify-content:center;min-height:100vh;text-align:center;">
    <div class="animate-scale-in">
        <div style="font-size:8rem;margin-bottom:1rem;">&#128274;</div>
        <h1 style="font-size:3rem;color:var(--warning);">Access Denied</h1>
        <h2 style="color:var(--text-secondary);margin-bottom:1rem;">403 Forbidden</h2>
        <p style="color:var(--text-muted);max-width:400px;margin:0 auto 2rem;">
            You don't have permission to access this page. This area is restricted to administrators only.
        </p>
        <a href="${pageContext.request.contextPath}/user/dashboard" class="btn btn-primary btn-lg">&#127968; Go to Dashboard</a>
    </div>
</body>
</html>
