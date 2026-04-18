package com.feedback.model;

/**
 * Model class for Feedback Entity.
 * Represents the structure of a feedback entry.
 */
public class Feedback {
    private int id;
    private String name;
    private String message;
    private int rating;

    // Constructors
    public Feedback() {}

    public Feedback(String name, String message, int rating) {
        this.name = name;
        this.message = message;
        this.rating = rating;
    }

    public Feedback(int id, String name, String message, int rating) {
        this.id = id;
        this.name = name;
        this.message = message;
        this.rating = rating;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "Feedback [id=" + id + ", name=" + name + ", message=" + message + ", rating=" + rating + "]";
    }
}
