<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String house = (String) request.getAttribute("house");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Your Hogwarts House</title>
    <link rel="stylesheet" href="css/result.css">
    <link href="https://fonts.googleapis.com/css2?family=Cinzel:wght@600&display=swap" rel="stylesheet">
</head>
<body>
<div class="result-container">
    <h1>✨ The Sorting Hat Has Spoken! ✨</h1>
    <div class="house-box <%= house.toLowerCase() %>">
        <p>You belong to...</p>
        <h2><%= house %></h2>
    </div>
    <a class="home-btn" href="index.jsp">Back to Home</a>
</div>
</body>
</html>
