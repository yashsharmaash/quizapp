package com.quiz.harrypotterquizapp.servlet;

import com.quiz.harrypotterquizapp.util.DBUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@WebServlet("/signup")
public class SignupServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get user input from request
        String name = request.getParameter("name");
        String ageStr = request.getParameter("age");
        String email = request.getParameter("email");
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        int age;

        // Validate age input
        try {
            age = Integer.parseInt(ageStr);
            if (age < 10 || age > 100) {
                response.sendRedirect("signup.jsp?error=invalidage");
                return;
            }
        } catch (NumberFormatException e) {
            response.sendRedirect("signup.jsp?error=invalidage");
            return;
        }

        try (Connection conn = DBUtil.getConnection()) {
            String sql = "INSERT INTO users (name, age, email, username, password) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, name);
            stmt.setInt(2, age);
            stmt.setString(3, email);
            stmt.setString(4, username);
            stmt.setString(5, password); // In production: Hash this!

            int rowsInserted = stmt.executeUpdate();
            if (rowsInserted > 0) {
                // Store user info in session
                HttpSession session = request.getSession();
                session.setAttribute("username", username);
                session.setAttribute("name", name);

                // Redirect to quiz.jsp
                response.sendRedirect("quiz");
            } else {
                response.sendRedirect("signup.jsp?error=failed");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            // Optionally check SQL state for duplicate email/username
            response.sendRedirect("signup.jsp?error=db");
        }
    }
}
