-- Event Management System Database Schema
-- MySQL Database Creation and Table Definitions

-- Create Database
CREATE DATABASE IF NOT EXISTS event_management_db;
USE event_management_db;

-- ====================================
-- Users Table
-- ====================================
CREATE TABLE IF NOT EXISTS users (
    user_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'USER',
    phone VARCHAR(15),
    address VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_email (email),
    INDEX idx_role (role)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ====================================
-- Events Table
-- ====================================
CREATE TABLE IF NOT EXISTS events (
    event_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    description LONGTEXT NOT NULL,
    event_date DATETIME NOT NULL,
    location VARCHAR(255) NOT NULL,
    capacity INT NOT NULL,
    category VARCHAR(100),
    registered_count INT NOT NULL DEFAULT 0,
    status VARCHAR(50) NOT NULL DEFAULT 'UPCOMING',
    organizer VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_status (status),
    INDEX idx_event_date (event_date),
    INDEX idx_location (location),
    INDEX idx_category (category)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ====================================
-- Registrations Table
-- ====================================
CREATE TABLE IF NOT EXISTS registrations (
    registration_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    event_id BIGINT NOT NULL,
    registration_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(50) NOT NULL DEFAULT 'CONFIRMED',
    notes LONGTEXT,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (event_id) REFERENCES events(event_id) ON DELETE CASCADE,
    UNIQUE KEY uk_user_event (user_id, event_id),
    INDEX idx_user_id (user_id),
    INDEX idx_event_id (event_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ====================================
-- Event Media Table
-- ====================================
CREATE TABLE IF NOT EXISTS event_media (
    media_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    event_id BIGINT NOT NULL,
    file_type VARCHAR(50) NOT NULL,
    file_path LONGTEXT NOT NULL,
    media_name VARCHAR(255),
    file_size BIGINT NOT NULL,
    upload_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    month_year VARCHAR(10),
    FOREIGN KEY (event_id) REFERENCES events(event_id) ON DELETE CASCADE,
    INDEX idx_event_id (event_id),
    INDEX idx_file_type (file_type),
    INDEX idx_month_year (month_year)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ====================================
-- Sample Data for Testing
-- ====================================

-- Insert Sample Users
INSERT INTO users (name, email, password, role, phone, address) VALUES
('Admin User', 'admin@example.com', 'admin123', 'ADMIN', '9876543210', 'Admin Address'),
('John Doe', 'john@example.com', 'john123', 'USER', '9876543211', '123 Main St'),
('Jane Smith', 'jane@example.com', 'jane123', 'USER', '9876543212', '456 Oak Ave');

-- Insert Sample Events
INSERT INTO events (title, description, event_date, location, capacity, category, status, organizer) VALUES
('Spring Tech Conference', 'Annual technology conference featuring industry leaders', '2024-05-15 09:00:00', 'Convention Center, New York', 500, 'Conference', 'UPCOMING', 'Tech Corp'),
('Web Development Workshop', 'Hands-on workshop on modern web development techniques', '2024-04-20 10:00:00', 'Meeting Room A, Tech Hub', 50, 'Workshop', 'UPCOMING', 'Dev Academy'),
('AI & Machine Learning Seminar', 'Learn the latest in AI and ML technologies', '2024-06-10 14:00:00', 'Auditorium, Silicon Valley', 200, 'Seminar', 'UPCOMING', 'AI Research Lab');

-- Insert Sample Registrations
INSERT INTO registrations (user_id, event_id, status) VALUES
(2, 1, 'CONFIRMED'),
(2, 2, 'CONFIRMED'),
(3, 1, 'CONFIRMED'),
(3, 3, 'CONFIRMED');

-- Update registered count for events
UPDATE events SET registered_count = (SELECT COUNT(*) FROM registrations WHERE event_id = events.event_id);

-- ====================================
-- Views and Queries for Analytics
-- ====================================

-- View: Event Details with Registration Count
CREATE VIEW event_summary AS
SELECT 
    e.event_id,
    e.title,
    e.event_date,
    e.location,
    e.capacity,
    e.registered_count,
    (e.capacity - e.registered_count) as available_seats,
    ROUND((e.registered_count / e.capacity) * 100, 2) as occupancy_percentage,
    e.status,
    COUNT(r.registration_id) as confirmed_registrations
FROM events e
LEFT JOIN registrations r ON e.event_id = r.event_id AND r.status = 'CONFIRMED'
GROUP BY e.event_id, e.title, e.event_date, e.location, e.capacity, e.registered_count, e.status;

-- View: User Registrations Summary
CREATE VIEW user_registrations_summary AS
SELECT 
    u.user_id,
    u.name,
    u.email,
    COUNT(r.registration_id) as total_registrations,
    SUM(CASE WHEN r.status = 'CONFIRMED' THEN 1 ELSE 0 END) as confirmed_registrations,
    SUM(CASE WHEN r.status = 'ATTENDED' THEN 1 ELSE 0 END) as attended_events
FROM users u
LEFT JOIN registrations r ON u.user_id = r.user_id
WHERE u.role = 'USER'
GROUP BY u.user_id, u.name, u.email;

-- Query: Monthly event records
SELECT 
    MONTH(event_date) as month,
    YEAR(event_date) as year,
    COUNT(*) as total_events,
    SUM(registered_count) as total_registrations
FROM events
GROUP BY YEAR(event_date), MONTH(event_date)
ORDER BY YEAR(event_date) DESC, MONTH(event_date) DESC;
