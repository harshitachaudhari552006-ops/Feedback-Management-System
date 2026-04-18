package com.feedback.dao;

import com.feedback.model.Feedback;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object (DAO) for Feedback Management.
 * Contains methods for interacting with the database.
 */
public class FeedbackDAO {

    /**
     * Inserts a new feedback into the database.
     * @param feedback The feedback object to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addFeedback(Feedback feedback) {
        String query = "INSERT INTO feedback (name, message, rating) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, feedback.getName());
            stmt.setString(2, feedback.getMessage());
            stmt.setInt(3, feedback.getRating());
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error adding feedback: " + e.getMessage());
        }
        return false;
    }

    /**
     * Retrieves all feedback entries from the database.
     * @return List of feedback entries.
     */
    public List<Feedback> getAllFeedback() {
        List<Feedback> feedbackList = new ArrayList<>();
        String query = "SELECT * FROM feedback";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                feedbackList.add(new Feedback(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("message"),
                        rs.getInt("rating")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving feedback: " + e.getMessage());
        }
        return feedbackList;
    }

    /**
     * Deletes feedback by ID.
     * @param id The ID of the feedback to delete.
     * @return true if deleted successfully, false otherwise.
     */
    public boolean deleteFeedback(int id) {
        String query = "DELETE FROM feedback WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, id);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting feedback: " + e.getMessage());
        }
        return false;
    }

    /**
     * Searches feedback by name.
     * @param name The name to search for.
     * @return List of feedback entries matching the name.
     */
    public List<Feedback> searchByName(String name) {
        List<Feedback> feedbackList = new ArrayList<>();
        String query = "SELECT * FROM feedback WHERE name LIKE ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, "%" + name + "%");
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    feedbackList.add(new Feedback(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("message"),
                            rs.getInt("rating")
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error searching feedback: " + e.getMessage());
        }
        return feedbackList;
    }
}
