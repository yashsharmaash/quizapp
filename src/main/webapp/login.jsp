<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Login - Hogwarts Quiz</title>
    <link rel="stylesheet" href="css/login.css">
</head>
<body>
<div class="login-container">
    <h1>Login to the Wizarding World</h1>

    <form action="login" method="post">
        <label for="username">Username or email</label>
        <input type="text" id="username" name="username" required pattern=".{3,}" title="At least 3 characters">

        <label for="password">Password</label>
        <input type="password" id="password" name="password" required pattern=".{6,}" title="At least 6 characters">

        <button type="submit">Login</button>

        <%
            String error = request.getParameter("error");
            if ("invalid".equals(error)) {
        %>
        <p class="error-msg">Invalid username or password.</p>
        <% } %>
    </form>

    <p class="signup-link">Not a student yet? <a href="signup.jsp">Enroll here</a></p>
</div>
</body>
</html>
