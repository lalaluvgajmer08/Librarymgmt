<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>500 - Server Error | CollLib</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css">
</head>
<body style="display:flex;align-items:center;justify-content:center;min-height:100vh;text-align:center;">
    <div class="animate-scale-in">
        <div style="font-size:8rem;margin-bottom:1rem;">&#128165;</div>
        <h1 style="font-size:4rem;color:var(--danger);">500</h1>
        <h2 style="color:var(--text-secondary);margin-bottom:1rem;">Internal Server Error</h2>
        <p style="color:var(--text-muted);max-width:400px;margin:0 auto 2rem;">
            Something went wrong on our end. Please try again later or contact support.
        </p>
        <div style="display:flex;gap:1rem;justify-content:center;">
            <a href="${pageContext.request.contextPath}/" class="btn btn-primary btn-lg">&#127968; Go Home</a>
            <a href="javascript:history.back()" class="btn btn-secondary btn-lg">&#8592; Go Back</a>
        </div>
    </div>
</body>
</html>
