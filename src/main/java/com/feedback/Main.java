package com.feedback;

import com.feedback.view.FeedbackView;

/**
 * Main class to run the Feedback Management System.
 */
public class Main {
    public static void main(String[] args) {
        // Create an instance of the FeedbackView and start it
        FeedbackView view = new FeedbackView();
        view.start();
    }
}
