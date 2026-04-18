package com.feedback.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Utility class for managing MySQL connection.
 */
public class DBConnection {
    // Database configuration
    private static final String URL = "jdbc:mysql://localhost:3306/feedback_db";
    private static final String USER = "root"; // Default MySQL username
    private static final String PASSWORD = "8374612"; // Default MySQL password (replace with actual)

    /**
     * Obtains a connection to the database.
     * 
     * @return Connection object if connection successful, null otherwise.
     */
    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Load MySQL JDBC Driver (Optional for newer versions but good practice)
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Database connection failed: " + e.getMessage());
        }
        return conn;
    }
}
