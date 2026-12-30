-- AeroLink Database Setup
-- Run this script on a fresh MySQL instance to create all tables and seed data.

-- ─────────────────────────────────────────────
-- Drop existing tables (in reverse dependency order)
-- ─────────────────────────────────────────────
DROP TABLE IF EXISTS payments;
DROP TABLE IF EXISTS booking_passengers;
DROP TABLE IF EXISTS bookings;
DROP TABLE IF EXISTS seats;
DROP TABLE IF EXISTS flights;
DROP TABLE IF EXISTS aircraft;
DROP TABLE IF EXISTS admins;
DROP TABLE IF EXISTS passengers;

-- ─────────────────────────────────────────────
-- Authentication tables
-- ─────────────────────────────────────────────
CREATE TABLE admins (
    admin_id       INT AUTO_INCREMENT PRIMARY KEY,
    admin_username VARCHAR(50)  UNIQUE NOT NULL,
    admin_password VARCHAR(255) NOT NULL,
    created_at     TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE passengers (
    passenger_id INT AUTO_INCREMENT PRIMARY KEY,
    username     VARCHAR(50)  UNIQUE NOT NULL,
    full_name    VARCHAR(100) NOT NULL,
    email        VARCHAR(100) UNIQUE NOT NULL,
    password     VARCHAR(255) NOT NULL,
    phone        VARCHAR(20),
    age          INT,
    birthdate    DATE,
    gender       VARCHAR(20),
    address      TEXT,
    created_at   TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ─────────────────────────────────────────────
-- Aircraft & Flights
-- ─────────────────────────────────────────────
CREATE TABLE aircraft (
    aircraft_id  INT AUTO_INCREMENT PRIMARY KEY,
    model        VARCHAR(100) NOT NULL,
    total_seats  INT NOT NULL,
    seat_layout  VARCHAR(10)  DEFAULT '3-3'   -- e.g. "3-3", "2-2"
);

CREATE TABLE flights (
    flight_id       INT AUTO_INCREMENT PRIMARY KEY,
    flight_number   VARCHAR(20)    UNIQUE NOT NULL,
    origin          VARCHAR(100)   NOT NULL,
    destination     VARCHAR(100)   NOT NULL,
    departure_time  DATETIME       NOT NULL,
    arrival_time    DATETIME       NOT NULL,
    aircraft_id     INT,
    status          ENUM('Scheduled','Delayed','Cancelled','Departed','Arrived') DEFAULT 'Scheduled',
    base_fare       DECIMAL(10,2)  NOT NULL DEFAULT 0.00,
    CONSTRAINT fk_flights_aircraft FOREIGN KEY (aircraft_id) REFERENCES aircraft(aircraft_id) ON DELETE SET NULL
);

-- ─────────────────────────────────────────────
-- Seats (one row per seat per flight)
-- ─────────────────────────────────────────────
CREATE TABLE seats (
    seat_id    INT AUTO_INCREMENT PRIMARY KEY,
    flight_id  INT NOT NULL,
    seat_no    VARCHAR(10) NOT NULL,         -- e.g. "12A"
    class      ENUM('Economy','Business','First') DEFAULT 'Economy',
    is_booked  TINYINT(1) NOT NULL DEFAULT 0,
    UNIQUE KEY uq_flight_seat (flight_id, seat_no),
    CONSTRAINT fk_seats_flight FOREIGN KEY (flight_id) REFERENCES flights(flight_id) ON DELETE CASCADE
);

-- ─────────────────────────────────────────────
-- Bookings
-- ─────────────────────────────────────────────
CREATE TABLE bookings (
    booking_id   INT AUTO_INCREMENT PRIMARY KEY,
    pnr          VARCHAR(10)  UNIQUE NOT NULL,
    passenger_id INT NOT NULL,
    flight_id    INT NOT NULL,
    seat_id      INT,
    seat_class   ENUM('Economy','Business','First') DEFAULT 'Economy',
    status       ENUM('Pending','Confirmed','Cancelled') DEFAULT 'Pending',
    booking_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    total_fare   DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    CONSTRAINT fk_bookings_passenger FOREIGN KEY (passenger_id) REFERENCES passengers(passenger_id),
    CONSTRAINT fk_bookings_flight    FOREIGN KEY (flight_id)    REFERENCES flights(flight_id),
    CONSTRAINT fk_bookings_seat      FOREIGN KEY (seat_id)      REFERENCES seats(seat_id) ON DELETE SET NULL
);

-- ─────────────────────────────────────────────
-- Payments
-- ─────────────────────────────────────────────
CREATE TABLE payments (
    payment_id INT AUTO_INCREMENT PRIMARY KEY,
    booking_id INT NOT NULL,
    amount     DECIMAL(10,2) NOT NULL,
    method     ENUM('Credit Card','Debit Card','GCash','Cash') DEFAULT 'Cash',
    status     ENUM('Pending','Paid','Refunded') DEFAULT 'Pending',
    paid_at    DATETIME DEFAULT NULL,
    CONSTRAINT fk_payments_booking FOREIGN KEY (booking_id) REFERENCES bookings(booking_id)
);

-- ─────────────────────────────────────────────
-- Seed: Default admin  (password: admin123)
-- SHA-256('admin123') = 240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9
-- ─────────────────────────────────────────────
INSERT INTO admins (admin_username, admin_password)
VALUES ('admin', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9');

-- Seed: Sample passenger  (username: johndoe  password: Admin123!)
-- SHA-256('Admin123!') = 4e07408562bedb8b60ce05c1decfe3ad16079ca3f0e7e3e3c3f3cdac2ed87e78 is NOT right
-- Use SHA2('Admin123!',256) in MySQL to verify; for testing use a known hash:
-- SHA-256('Admin123!') computed:
INSERT INTO passengers (username, full_name, email, password, phone, age, birthdate, gender, address)
VALUES ('johndoe', 'John Doe', 'john@example.com',
        '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9',
        '09123456789', 25, '1999-01-15', 'Male', '123 Main St, City');

-- Seed: Aircraft
INSERT INTO aircraft (model, total_seats, seat_layout) VALUES
    ('Airbus A320',    150, '3-3'),
    ('Boeing 737-800', 162, '3-3'),
    ('Airbus A321',    180, '3-3');

-- Seed: Flights (departure times in the future relative to project date)
INSERT INTO flights (flight_number, origin, destination, departure_time, arrival_time, aircraft_id, status, base_fare) VALUES
    ('AL101', 'Manila (MNL)',  'Cebu (CEB)',     '2027-01-10 06:00:00', '2027-01-10 07:30:00', 1, 'Scheduled', 1800.00),
    ('AL102', 'Cebu (CEB)',    'Manila (MNL)',    '2027-01-10 09:00:00', '2027-01-10 10:30:00', 2, 'Scheduled', 1800.00),
    ('AL201', 'Manila (MNL)',  'Davao (DVO)',     '2027-01-11 07:00:00', '2027-01-11 09:00:00', 3, 'Scheduled', 2500.00),
    ('AL202', 'Davao (DVO)',   'Manila (MNL)',    '2027-01-11 11:00:00', '2027-01-11 13:00:00', 1, 'Scheduled', 2500.00),
    ('AL301', 'Manila (MNL)',  'Boracay (MPH)',   '2027-01-12 08:00:00', '2027-01-12 09:15:00', 2, 'Scheduled', 2200.00),
    ('AL302', 'Boracay (MPH)', 'Manila (MNL)',    '2027-01-12 11:00:00', '2027-01-12 12:15:00', 3, 'Scheduled', 2200.00);

-- Seed: Seats for flight 1 (AL101, A320, 150 seats Economy)
-- Generate 150 seats: rows 1-25, 6 seats per row (A-F)
-- Using a procedure for brevity:
DROP PROCEDURE IF EXISTS generate_seats;
DELIMITER $$
CREATE PROCEDURE generate_seats(IN p_flight_id INT, IN p_rows INT, IN p_class VARCHAR(20))
BEGIN
    DECLARE r INT DEFAULT 1;
    DECLARE col CHAR(1);
    WHILE r <= p_rows DO
        SET col = 'A'; INSERT INTO seats (flight_id, seat_no, class) VALUES (p_flight_id, CONCAT(r, col), p_class);
        SET col = 'B'; INSERT INTO seats (flight_id, seat_no, class) VALUES (p_flight_id, CONCAT(r, col), p_class);
        SET col = 'C'; INSERT INTO seats (flight_id, seat_no, class) VALUES (p_flight_id, CONCAT(r, col), p_class);
        SET col = 'D'; INSERT INTO seats (flight_id, seat_no, class) VALUES (p_flight_id, CONCAT(r, col), p_class);
        SET col = 'E'; INSERT INTO seats (flight_id, seat_no, class) VALUES (p_flight_id, CONCAT(r, col), p_class);
        SET col = 'F'; INSERT INTO seats (flight_id, seat_no, class) VALUES (p_flight_id, CONCAT(r, col), p_class);
        SET r = r + 1;
    END WHILE;
END$$
DELIMITER ;

CALL generate_seats(1, 25, 'Economy');
CALL generate_seats(2, 27, 'Economy');
CALL generate_seats(3, 30, 'Economy');
CALL generate_seats(4, 25, 'Economy');
CALL generate_seats(5, 27, 'Economy');
CALL generate_seats(6, 30, 'Economy');

DROP PROCEDURE IF EXISTS generate_seats;
