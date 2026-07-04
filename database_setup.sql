-- AeroLink Database Setup
-- This script creates the proper table structure for authentication

-- Drop existing tables if they exist (for clean setup)
DROP TABLE IF EXISTS admins;
DROP TABLE IF EXISTS passengers;

-- Create admins table (simplified - for staff/admin users only)
CREATE TABLE admins (
    admin_id INT AUTO_INCREMENT PRIMARY KEY,
    admin_username VARCHAR(50) UNIQUE NOT NULL,
    admin_password VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create passengers table (for regular customers who book flights)
CREATE TABLE passengers (
    passenger_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    phone VARCHAR(20),
    age INT,
    birthdate DATE,
    gender VARCHAR(20),
    address TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Insert a default admin account (username: admin, password: admin123)
-- Password is SHA-256 hashed
INSERT INTO admins (admin_username, admin_password)
VALUES ('admin', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9');

-- Insert sample passenger data for testing
-- Password is SHA-256 hashed (pass123)
INSERT INTO passengers (username, full_name, email, password, phone, age, birthdate, gender, address)
VALUES ('johndoe', 'John Doe', 'john@example.com', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', '09123456789', 25, '1999-01-15', 'Male', '123 Main St, City');
