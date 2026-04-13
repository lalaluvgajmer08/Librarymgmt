<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="description" content="Contact CollLib support team for help and inquiries">
    <title>Contact Us - CollLib</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css">
</head>
<body>
    <div class="page-wrapper">
        <jsp:include page="/WEB-INF/views/common/sidebar.jsp"/>

        <main class="main-content animate-fade-in">
            <div class="page-header">
                <h1>&#9993; Contact Us</h1>
                <p>Get in touch with our support team.</p>
            </div>

            <div style="display:grid;grid-template-columns:1fr 1fr;gap:var(--space-xl);">
                <!-- Contact Form -->
                <div class="card">
                    <h3 style="margin-bottom:var(--space-lg);">Send us a Message</h3>
                    <form action="#" method="POST" id="contactForm">
                        <div class="form-group">
                            <label class="form-label" for="contactName">Your Name</label>
                            <input type="text" id="contactName" name="name" class="form-control" placeholder="Full name" required>
                        </div>
                        <div class="form-group">
                            <label class="form-label" for="contactEmail">Email Address</label>
                            <input type="email" id="contactEmail" name="email" class="form-control" placeholder="you@example.com" required>
                        </div>
                        <div class="form-group">
                            <label class="form-label" for="contactSubject">Subject</label>
                            <select id="contactSubject" name="subject" class="form-control">
                                <option value="">Select a topic</option>
                                <option value="general">General Inquiry</option>
                                <option value="support">Technical Support</option>
                                <option value="feedback">Feedback</option>
                                <option value="bug">Report a Bug</option>
                                <option value="other">Other</option>
                            </select>
                        </div>
                        <div class="form-group">
                            <label class="form-label" for="contactMessage">Message</label>
                            <textarea id="contactMessage" name="message" class="form-control" rows="5" placeholder="How can we help you?" required></textarea>
                        </div>
                        <button type="submit" class="btn btn-primary btn-lg btn-block">
                            &#10132; Send Message
                        </button>
                    </form>
                </div>

                <!-- Contact Info -->
                <div>
                    <div class="card mb-3">
                        <h3 style="margin-bottom:var(--space-lg);">&#128205; Our Location</h3>
                        <p><strong>Itahari International College</strong></p>
                        <p>Itahari, Sunsari, Nepal</p>
                        <p style="color:var(--text-muted);margin-top:var(--space-md);">
                            Affiliated with London Metropolitan University, UK
                        </p>
                    </div>

                    <div class="card mb-3">
                        <h3 style="margin-bottom:var(--space-lg);">&#128222; Contact Details</h3>
                        <div style="display:flex;flex-direction:column;gap:var(--space-md);">
                            <div class="d-flex align-center gap-2">
                                <span style="font-size:1.2rem;">&#128231;</span>
                                <span>library@iic.edu.np</span>
                            </div>
                            <div class="d-flex align-center gap-2">
                                <span style="font-size:1.2rem;">&#128222;</span>
                                <span>+977 025-585000</span>
                            </div>
                            <div class="d-flex align-center gap-2">
                                <span style="font-size:1.2rem;">&#128337;</span>
                                <span>Sun - Fri: 7:00 AM - 5:00 PM</span>
                            </div>
                        </div>
                    </div>

                    <div class="card">
                        <h3 style="margin-bottom:var(--space-lg);">&#128640; Quick Links</h3>
                        <div style="display:flex;flex-direction:column;gap:var(--space-sm);">
                            <a href="${pageContext.request.contextPath}/about.jsp">About CollLib</a>
                            <a href="${pageContext.request.contextPath}/auth/register">Create an Account</a>
                            <a href="${pageContext.request.contextPath}/auth/login">Sign In</a>
                        </div>
                    </div>
                </div>
            </div>
        </main>
    </div>
    <script src="${pageContext.request.contextPath}/js/ui.js"></script>
</body>
</html>
