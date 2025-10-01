<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Signup - Hogwarts Quiz</title>
    <link rel="stylesheet" href="css/signup.css">
</head>
<body>

<div class="signup-container">
    <h1>Join the Wizarding World</h1>

    <% if (request.getParameter("error") != null) { %>
    <div class="error-message">⚠️ Something went wrong. Please try again.</div>
    <% } %>

    <form action="signup" method="post">
        <label for="name">Name <span>*</span></label>
        <input type="text" id="name" name="name" required pattern="^[A-Za-z\s]{2,50}$" title="Only letters and spaces. 2-50 characters.">

        <label for="age">Age</label>
        <input type="number" id="age" name="age" min="10" max="100" title="Enter a valid age between 10 and 100.">

        <label for="email">Email <span>*</span></label>
        <input type="email" id="email" name="email" required pattern="^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$" title="Enter a valid email address.">

        <label for="username">Username <span>*</span></label>
        <input type="text" id="username" name="username" required pattern="^[a-zA-Z0-9_]{4,20}$" title="4-20 characters. Letters, numbers, underscores only.">

        <label for="password">Password <span>*</span></label>
        <input type="password" id="password" name="password" required
               pattern="^(?=.*[A-Z])(?=.*[a-z])(?=.*\d)(?=.*[\W_]).{8,}$"
               title="Password must be at least 8 characters, with uppercase, lowercase, digit, and special character.">

        <button type="submit">Sign Up</button>
    </form>


    <p class="login-link">Already a member? <a href="login.jsp">Login here</a></p>
</div>

</body>
</html>
