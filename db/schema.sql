-- Database initialization script for Feedback Management System

-- Create the database if it doesn't already exist
CREATE DATABASE IF NOT EXISTS feedback_db;

-- Use the database
USE feedback_db;

-- Create the feedback table
CREATE TABLE IF NOT EXISTS feedback (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    message VARCHAR(255) NOT NULL,
    rating INT CHECK (rating BETWEEN 1 AND 5)
);

-- Insert some initial data (Optional)
INSERT INTO feedback (name, message, rating) VALUES ('Alice', 'Great user experience!', 5);
INSERT INTO feedback (name, message, rating) VALUES ('Bob', 'Good design, but can be improved.', 4);
INSERT INTO feedback (name, message, rating) VALUES ('Charlie', 'Could not find help documentation.', 2);
