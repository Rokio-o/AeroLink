package com.mycompany.airlinereservationsystem.model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Data-access layer for the bookings table.
 */
public class BookingModel {

    // ── PNR generation ────────────────────────────────────────────────────────

    /** Generates a unique 6-character alphanumeric PNR. */
    public String generatePNR() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random rng = new Random();
        String pnr;
        do {
            StringBuilder sb = new StringBuilder(6);
            for (int i = 0; i < 6; i++) sb.append(chars.charAt(rng.nextInt(chars.length())));
            pnr = sb.toString();
        } while (pnrExists(pnr));
        return pnr;
    }

    private boolean pnrExists(String pnr) {
        String sql = "SELECT COUNT(*) FROM bookings WHERE pnr = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, pnr);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return rs.getInt(1) > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    // ── Fare calculation ──────────────────────────────────────────────────────

    /**
     * Fare = baseFare × class multiplier + taxes (10 %).
     * Economy: 1×, Business: 2×, First: 3×
     */
    public double calculateFare(double baseFare, String seatClass) {
        double multiplier = switch (seatClass) {
            case "Business" -> 2.0;
            case "First"    -> 3.0;
            default         -> 1.0;
        };
        double subtotal = baseFare * multiplier;
        double tax = subtotal * 0.10;
        return Math.round((subtotal + tax) * 100.0) / 100.0;
    }

    // ── Create booking (atomic: marks seat + inserts booking) ─────────────────

    /**
     * Creates a Pending booking in a single transaction:
     *   1. Marks the seat as booked.
     *   2. Inserts the booking row.
     * Returns the generated booking_id, or -1 on failure.
     */
    public int createBooking(int passengerId, int flightId, int seatId,
                             String seatClass, double totalFare) {
        String pnr = generatePNR();

        String markSeat  = "UPDATE seats SET is_booked = 1 WHERE seat_id = ? AND is_booked = 0";
        String insertBk  = "INSERT INTO bookings (pnr, passenger_id, flight_id, seat_id, " +
                           "seat_class, status, total_fare) VALUES (?,?,?,?,?,'Pending',?)";

        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            try {
                // 1. Reserve seat
                PreparedStatement seatStmt = conn.prepareStatement(markSeat);
                seatStmt.setInt(1, seatId);
                if (seatStmt.executeUpdate() == 0) {
                    conn.rollback();
                    return -1; // seat already taken
                }

                // 2. Insert booking
                PreparedStatement bkStmt = conn.prepareStatement(insertBk, Statement.RETURN_GENERATED_KEYS);
                bkStmt.setString(1, pnr);
                bkStmt.setInt(2, passengerId);
                bkStmt.setInt(3, flightId);
                bkStmt.setInt(4, seatId);
                bkStmt.setString(5, seatClass);
                bkStmt.setDouble(6, totalFare);
                bkStmt.executeUpdate();

                ResultSet keys = bkStmt.getGeneratedKeys();
                if (keys.next()) {
                    int bookingId = keys.getInt(1);
                    conn.commit();
                    return bookingId;
                }
                conn.rollback();
            } catch (SQLException ex) {
                conn.rollback();
                ex.printStackTrace();
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return -1;
    }

    /** Confirms a booking (after payment). */
    public boolean confirmBooking(int bookingId) {
        String sql = "UPDATE bookings SET status = 'Confirmed' WHERE booking_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, bookingId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    /**
     * Cancels a booking and releases the seat atomically.
     */
    public boolean cancelBooking(int bookingId) {
        String getSeatSql   = "SELECT seat_id FROM bookings WHERE booking_id = ?";
        String cancelSql    = "UPDATE bookings SET status = 'Cancelled' WHERE booking_id = ?";
        String releaseSql   = "UPDATE seats SET is_booked = 0 WHERE seat_id = ?";

        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            try {
                PreparedStatement gs = conn.prepareStatement(getSeatSql);
                gs.setInt(1, bookingId);
                ResultSet rs = gs.executeQuery();
                int seatId = rs.next() ? rs.getInt("seat_id") : -1;

                PreparedStatement cs = conn.prepareStatement(cancelSql);
                cs.setInt(1, bookingId);
                cs.executeUpdate();

                if (seatId > 0) {
                    PreparedStatement rel = conn.prepareStatement(releaseSql);
                    rel.setInt(1, seatId);
                    rel.executeUpdate();
                }
                conn.commit();
                return true;
            } catch (SQLException ex) {
                conn.rollback();
                ex.printStackTrace();
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    // ── Queries ───────────────────────────────────────────────────────────────

    /** Returns all bookings for a passenger, newest first. */
    public List<Booking> getBookingsByPassenger(int passengerId) {
        List<Booking> list = new ArrayList<>();
        String sql =
            "SELECT b.*, s.seat_no, " +
            "       f.flight_number, f.origin, f.destination, f.departure_time, f.arrival_time " +
            "FROM bookings b " +
            "JOIN flights f ON b.flight_id = f.flight_id " +
            "LEFT JOIN seats s ON b.seat_id = s.seat_id " +
            "WHERE b.passenger_id = ? " +
            "ORDER BY b.booking_date DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, passengerId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    /** Fetches a single booking by its ID. */
    public Booking getBookingById(int bookingId) {
        String sql =
            "SELECT b.*, s.seat_no, " +
            "       f.flight_number, f.origin, f.destination, f.departure_time, f.arrival_time " +
            "FROM bookings b " +
            "JOIN flights f ON b.flight_id = f.flight_id " +
            "LEFT JOIN seats s ON b.seat_id = s.seat_id " +
            "WHERE b.booking_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, bookingId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    // ── Mapping ───────────────────────────────────────────────────────────────

    private Booking mapRow(ResultSet rs) throws SQLException {
        Booking b = new Booking();
        b.setBookingId(rs.getInt("booking_id"));
        b.setPnr(rs.getString("pnr"));
        b.setPassengerId(rs.getInt("passenger_id"));
        b.setFlightId(rs.getInt("flight_id"));
        b.setSeatId(rs.getInt("seat_id"));
        b.setSeatNo(rs.getString("seat_no"));
        b.setSeatClass(rs.getString("seat_class"));
        b.setStatus(rs.getString("status"));
        b.setBookingDate(rs.getString("booking_date"));
        b.setTotalFare(rs.getDouble("total_fare"));
        b.setFlightNumber(rs.getString("flight_number"));
        b.setOrigin(rs.getString("origin"));
        b.setDestination(rs.getString("destination"));
        b.setDepartureTime(rs.getString("departure_time"));
        b.setArrivalTime(rs.getString("arrival_time"));
        return b;
    }
}
