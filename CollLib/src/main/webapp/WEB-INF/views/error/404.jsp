<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>404 - Page Not Found | CollLib</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css">
</head>
<body style="display:flex;align-items:center;justify-content:center;min-height:100vh;text-align:center;">
    <div class="animate-scale-in">
        <div style="font-size:8rem;margin-bottom:1rem;">&#128533;</div>
        <h1 style="font-size:4rem;background:linear-gradient(135deg,var(--primary-light),var(--secondary-light));-webkit-background-clip:text;-webkit-text-fill-color:transparent;background-clip:text;">404</h1>
        <h2 style="color:var(--text-secondary);margin-bottom:1rem;">Page Not Found</h2>
        <p style="color:var(--text-muted);max-width:400px;margin:0 auto 2rem;">
            The page you're looking for doesn't exist or has been moved.
        </p>
        <a href="${pageContext.request.contextPath}/" class="btn btn-primary btn-lg">&#127968; Go Home</a>
    </div>
</body>
</html>
