package com.mycompany.airlinereservationsystem.model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data-access layer for the seats table.
 */
public class SeatModel {

    /**
     * Returns all seats for a given flight, ordered by seat number.
     * Each int[] is {seat_id, is_booked}; seat_no stored in a parallel String list.
     */
    public List<Seat> getSeatsForFlight(int flightId) {
        List<Seat> seats = new ArrayList<>();
        String sql = "SELECT seat_id, seat_no, class, is_booked FROM seats WHERE flight_id = ? ORDER BY seat_no";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, flightId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                seats.add(new Seat(
                    rs.getInt("seat_id"),
                    flightId,
                    rs.getString("seat_no"),
                    rs.getString("class"),
                    rs.getBoolean("is_booked")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return seats;
    }

    /** Marks a seat as booked. Returns true on success. */
    public boolean bookSeat(int seatId) {
        String sql = "UPDATE seats SET is_booked = 1 WHERE seat_id = ? AND is_booked = 0";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, seatId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    /** Releases a seat (sets is_booked = 0). Used on booking cancellation. */
    public boolean releaseSeat(int seatId) {
        String sql = "UPDATE seats SET is_booked = 0 WHERE seat_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, seatId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    /** Returns available (not booked) seat count for a flight. */
    public int getAvailableCount(int flightId) {
        String sql = "SELECT COUNT(*) FROM seats WHERE flight_id = ? AND is_booked = 0";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, flightId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }

    // ── Inner POJO ────────────────────────────────────────────────────────────

    public static class Seat {
        private final int     seatId;
        private final int     flightId;
        private final String  seatNo;
        private final String  seatClass;
        private       boolean booked;

        public Seat(int seatId, int flightId, String seatNo, String seatClass, boolean booked) {
            this.seatId    = seatId;
            this.flightId  = flightId;
            this.seatNo    = seatNo;
            this.seatClass = seatClass;
            this.booked    = booked;
        }

        public int     getSeatId()    { return seatId; }
        public int     getFlightId()  { return flightId; }
        public String  getSeatNo()    { return seatNo; }
        public String  getSeatClass() { return seatClass; }
        public boolean isBooked()     { return booked; }
        public void    setBooked(boolean b) { this.booked = b; }

        @Override public String toString() { return seatNo; }
    }
}
