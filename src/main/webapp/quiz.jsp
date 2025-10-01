<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.quiz.harrypotterquizapp.model.Question" %>
<%
    List<Question> questions = (List<Question>) request.getAttribute("questions");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Hogwarts House Quiz</title>
    <link rel="stylesheet" type="text/css" href="css/quiz.css">
    <link href="https://fonts.googleapis.com/css2?family=Cinzel:wght@600&display=swap" rel="stylesheet">
</head>
<body>
<div class="container">
    <h1>Discover Your Hogwarts House</h1>
    <form action="ResultServlet" method="post">
        <%
            int count = 1;
            for (Question q : questions) {
        %>
        <div class="question-block">
            <p class="question"><%= count++ %>. <%= q.getQuestionText() %></p>
            <div class="options">
                <label>
                    <input type="radio" name="q<%= q.getId() %>" value="1" required>
                    <%= q.getOption1() %>
                </label>
                <label>
                    <input type="radio" name="q<%= q.getId() %>" value="2">
                    <%= q.getOption2() %>
                </label>
                <label>
                    <input type="radio" name="q<%= q.getId() %>" value="3">
                    <%= q.getOption3() %>
                </label>
                <label>
                    <input type="radio" name="q<%= q.getId() %>" value="4">
                    <%= q.getOption4() %>
                </label>
            </div>
        </div>
        <% } %>

        <div class="submit-section">
            <button type="submit">Reveal My House</button>
        </div>
    </form>
</div>
</body>
</html>
