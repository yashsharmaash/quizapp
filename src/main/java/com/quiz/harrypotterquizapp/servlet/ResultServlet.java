package com.quiz.harrypotterquizapp.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/ResultServlet")
public class ResultServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int totalScore = 0;

        for (int i = 1; i <= 10; i++) {
            String answer = request.getParameter("q" + i);
            if (answer != null) {
                totalScore += Integer.parseInt(answer); // 1 to 4 based on house
            }
        }

        String house;
        if (totalScore >= 10 && totalScore <= 17) {
            house = "Gryffindor";
        } else if (totalScore >= 19 && totalScore <= 25) {
            house = "Ravenclaw";
        } else if (totalScore >= 26 && totalScore <= 32) {
            house = "Hufflepuff";
        } else if (totalScore >= 33 && totalScore <= 40) {
            house = "Slytherin";
        } else {
            house = "Undetermined";
        }

        request.setAttribute("house", house);
        request.getRequestDispatcher("result.jsp").forward(request, response);
    }
}
