package com.feedback.view;

import com.feedback.controller.FeedbackController;
import com.feedback.model.Feedback;
import java.util.List;
import java.util.Scanner;

/**
 * View class to interact with users via the console.
 * Provides a menu-driven interface for the application.
 */
public class FeedbackView {
    private final FeedbackController controller;
    private final Scanner scanner;

    public FeedbackView() {
        this.controller = new FeedbackController();
        this.scanner = new Scanner(System.in);
    }

    /**
     * Entry point for the Console-based feedback view.
     */
    public void start() {
        boolean exit = false;
        while (!exit) {
            System.out.println("\n===== FEEDBACK MANAGEMENT SYSTEM =====");
            System.out.println("1. Submit Feedback");
            System.out.println("2. View All Feedback");
            System.out.println("3. Delete Feedback");
            System.out.println("4. Search Feedback");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    submitFeedback();
                    break;
                case "2":
                    viewAllFeedback();
                    break;
                case "3":
                    deleteFeedback();
                    break;
                case "4":
                    searchFeedback();
                    break;
                case "0":
                    exit = true;
                    System.out.println("Exiting System. Thank you!");
                    break;
                default:
                    System.err.println("Invalid option. Please try again.");
            }
        }
    }

    /**
     * Logic for feedback submission.
     */
    private void submitFeedback() {
        try {
            System.out.print("Enter Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter Message: ");
            String message = scanner.nextLine();
            System.out.print("Enter Rating (1-5): ");
            int rating = Integer.parseInt(scanner.nextLine());

            if (rating < 1 || rating > 5) {
                System.err.println("Rating must be between 1 and 5.");
                return;
            }

            if (controller.addFeedback(name, message, rating)) {
                System.out.println("Feedback successfully submitted!");
            } else {
                System.err.println("Submission failed. Check database connection.");
            }
        } catch (NumberFormatException e) {
            System.err.println("Invalid rating. Please enter a number.");
        }
    }

    /**
     * Logic for displaying all feedback.
     */
    private void viewAllFeedback() {
        List<Feedback> feedbackList = controller.listAllFeedback();
        displayFeedbackTable(feedbackList);
    }

    /**
     * Logic for deleting feedback by ID.
     */
    private void deleteFeedback() {
        try {
            System.out.print("Enter Feedback ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine());
            if (controller.deleteFeedback(id)) {
                System.out.println("Feedback successfully deleted!");
            } else {
                System.err.println("No feedback found with ID: " + id);
            }
        } catch (NumberFormatException e) {
            System.err.println("Invalid ID. Please enter a number.");
        }
    }

    /**
     * Logic for searching feedback by name.
     */
    private void searchFeedback() {
        System.out.print("Enter Name to search: ");
        String name = scanner.nextLine();
        List<Feedback> feedbackList = controller.searchFeedback(name);
        displayFeedbackTable(feedbackList);
    }

    /**
     * Helper method to display a list of feedback in table format.
     */
    private void displayFeedbackTable(List<Feedback> list) {
        if (list.isEmpty()) {
            System.out.println("No feedback records available.");
            return;
        }
        System.out.format("+----+------------+------------------------------------------+--------+%n");
        System.out.format("| ID | Name       | Message                                  | Rating |%n");
        System.out.format("+----+------------+------------------------------------------+--------+%n");
        for (Feedback f : list) {
            System.out.format("| %-2d | %-10s | %-40s | %-6d |%n", f.getId(), f.getName(), f.getMessage(), f.getRating());
        }
        System.out.format("+----+------------+------------------------------------------+--------+%n");
    }
}
