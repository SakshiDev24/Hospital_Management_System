<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Hospital Management System | Login</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/login.css">
</head>

<body>

<div class="login-container">

    <div class="login-visual">
        <div class="brand">
            <div class="brand-icon">✚</div>
            <span>CarePoint</span>
        </div>

        <div class="visual-content">
            <span class="welcome-tag">HEALTHCARE MANAGEMENT</span>
            <h1>Better care.<br>Better management.</h1>
            <p>
                A smarter way to manage hospital operations,
                patient records and healthcare services.
            </p>

            <div class="medical-symbol">✚</div>
        </div>

        <div class="visual-footer">
            Your trusted hospital management platform.
        </div>
    </div>

    <div class="login-form-section">

        <div class="login-card">

            <div class="mobile-brand">
                <span>✚</span> CarePoint
            </div>

            <span class="form-label">WELCOME BACK</span>
            <h2>Sign in to your account</h2>
            <p class="subtitle">
                Please enter your details to continue.
            </p>

            <% if (request.getAttribute("error") != null) { %>
                <div class="error-message">
                    <%= request.getAttribute("error") %>
                </div>
            <% } %>

            <form method="post"
                  action="${pageContext.request.contextPath}/login">

                <label for="email">Email Address</label>
                <input
                    type="email"
                    id="email"
                    name="email"
                    placeholder="Enter your email"
                    autocomplete="username"
                    required>

                <label for="password">Password</label>

                <div class="password-wrapper">
                    <input
                        type="password"
                        id="password"
                        name="password"
                        placeholder="Enter your password"
                        autocomplete="current-password"
                        required>

                    <button type="button"
                            class="toggle-password"
                            onclick="togglePassword()">
                        Show
                    </button>
                </div>

                <button type="submit" class="login-button">
                    Sign In <span>→</span>
                </button>

            </form>

            <p class="security-note">
                <span>🔒</span>
                Secure access to hospital management
            </p>

        </div>

    </div>

</div>

<script>
function togglePassword() {
    const password = document.getElementById("password");
    const button = document.querySelector(".toggle-password");

    if (password.type === "password") {
        password.type = "text";
        button.textContent = "Hide";
    } else {
        password.type = "password";
        button.textContent = "Show";
    }
}
</script>

</body>
</html>