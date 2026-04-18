package com.feedback.controller;

import com.feedback.dao.FeedbackDAO;
import com.feedback.model.Feedback;
import java.util.List;

/**
 * Controller class to bridge View and DAO.
 * Handles incoming user requests from View and interacts with DAO.
 */
public class FeedbackController {
    private final FeedbackDAO feedbackDAO;

    public FeedbackController() {
        this.feedbackDAO = new FeedbackDAO();
    }

    /**
     * Handles adding a new feedback.
     */
    public boolean addFeedback(String name, String message, int rating) {
        Feedback feedback = new Feedback(name, message, rating);
        return feedbackDAO.addFeedback(feedback);
    }

    /**
     * Handles retrieving all feedback.
     */
    public List<Feedback> listAllFeedback() {
        return feedbackDAO.getAllFeedback();
    }

    /**
     * Handles deleting a feedback by ID.
     */
    public boolean deleteFeedback(int id) {
        return feedbackDAO.deleteFeedback(id);
    }

    /**
     * Handles searching feedback by name.
     */
    public List<Feedback> searchFeedback(String name) {
        return feedbackDAO.searchByName(name);
    }
}
