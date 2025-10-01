package com.quiz.harrypotterquizapp.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBUtil {

    private static final String URL;
    private static final String USER;
    private static final String PASSWORD;

    // Static initializer block: runs once when the class is loaded
    static {
        Properties props = new Properties();
        String tempUrl = null;
        String tempUser = null;
        String tempPassword = null;

        try (InputStream input = DBUtil.class.getClassLoader().getResourceAsStream("config.properties")) {

            if (input == null) {
                System.err.println("ERROR: Unable to find config.properties file. Make sure it's in src/main/resources.");
            } else {
                // Load the properties file
                props.load(input);
                tempUrl = props.getProperty("db.url");
                tempUser = props.getProperty("db.user");
                tempPassword = props.getProperty("db.password");
            }

            // Load the MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error during database configuration or driver loading.");
            e.printStackTrace();
            // This will cause the application to fail to start if the config is bad, which is good practice.
            throw new RuntimeException("Cannot initialize DBUtil class.", e);
        }

        // Assign the loaded values to the final static fields
        URL = tempUrl;
        USER = tempUser;
        PASSWORD = tempPassword;
    }

    public static Connection getConnection() throws SQLException {
        if (URL == null || USER == null || PASSWORD == null) {
            throw new SQLException("Database configuration is missing or failed to load from config.properties.");
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Optional: test method
    public static void main(String[] args) {
        try (Connection conn = getConnection()) {
            if (conn != null) {
                System.out.println("Connected to database successfully!");
            }
        } catch (SQLException e) {
            System.err.println("SQL Exception during DB connection test.");
            e.printStackTrace();
        }
    }
}