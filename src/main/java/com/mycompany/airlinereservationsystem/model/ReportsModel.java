package com.mycompany.airlinereservationsystem.model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data-access layer for the admin reports screen.
 * All queries use aggregate SQL — no Java-side computation needed.
 */
public class ReportsModel {

    // ── Summary KPI cards ─────────────────────────────────────────────────────

    /** Total confirmed bookings ever. */
    public int getTotalBookings() {
        return queryInt("SELECT COUNT(*) FROM bookings WHERE status = 'Confirmed'");
    }

    /** Total revenue from paid payments. */
    public double getTotalRevenue() {
        return queryDouble("SELECT COALESCE(SUM(amount),0) FROM payments WHERE status = 'Paid'");
    }

    /** Number of flights departing today. */
    public int getTodayFlightsCount() {
        return queryInt("SELECT COUNT(*) FROM flights WHERE DATE(departure_time) = CURDATE()");
    }

    /** Total registered passengers. */
    public int getTotalPassengers() {
        return queryInt("SELECT COUNT(*) FROM passengers");
    }

    // ── Today's flights table ─────────────────────────────────────────────────

    /**
     * Returns today's flights with booked/total seat counts.
     * Each row: [flight_no, origin, destination, departure, aircraft, status, booked, total, occupancy%]
     */
    public List<Object[]> getTodayFlights() {
        List<Object[]> rows = new ArrayList<>();
        String sql =
            "SELECT f.flight_number, f.origin, f.destination, f.departure_time, " +
            "       a.model AS aircraft, f.status, " +
            "       SUM(s.is_booked) AS booked, COUNT(s.seat_id) AS total " +
            "FROM flights f " +
            "LEFT JOIN aircraft a ON f.aircraft_id = a.aircraft_id " +
            "LEFT JOIN seats s    ON f.flight_id   = s.flight_id " +
            "WHERE DATE(f.departure_time) = CURDATE() " +
            "GROUP BY f.flight_id " +
            "ORDER BY f.departure_time";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                int booked = rs.getInt("booked");
                int total  = rs.getInt("total");
                String occ = total > 0
                    ? String.format("%.0f%%", booked * 100.0 / total)
                    : "N/A";
                rows.add(new Object[]{
                    rs.getString("flight_number"),
                    rs.getString("origin"),
                    rs.getString("destination"),
                    rs.getString("departure_time"),
                    rs.getString("aircraft"),
                    rs.getString("status"),
                    booked + " / " + total,
                    occ
                });
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return rows;
    }

    // ── Revenue by route ──────────────────────────────────────────────────────

    /**
     * Top routes by total confirmed revenue.
     * Each row: [origin, destination, confirmed_bookings, total_revenue]
     */
    public List<Object[]> getRevenueByRoute() {
        List<Object[]> rows = new ArrayList<>();
        String sql =
            "SELECT f.origin, f.destination, " +
            "       COUNT(b.booking_id) AS bookings, " +
            "       COALESCE(SUM(p.amount),0) AS revenue " +
            "FROM flights f " +
            "JOIN bookings b ON f.flight_id = b.flight_id AND b.status = 'Confirmed' " +
            "LEFT JOIN payments p ON b.booking_id = p.booking_id AND p.status = 'Paid' " +
            "GROUP BY f.origin, f.destination " +
            "ORDER BY revenue DESC " +
            "LIMIT 20";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                rows.add(new Object[]{
                    rs.getString("origin"),
                    rs.getString("destination"),
                    rs.getInt("bookings"),
                    String.format("₱ %.2f", rs.getDouble("revenue"))
                });
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return rows;
    }

    // ── All flights occupancy ─────────────────────────────────────────────────

    /**
     * Occupancy summary for all future/scheduled flights.
     * Each row: [flight_no, route, departure, booked, total, occupancy%]
     */
    public List<Object[]> getOccupancyReport() {
        List<Object[]> rows = new ArrayList<>();
        String sql =
            "SELECT f.flight_number, " +
            "       CONCAT(f.origin,' → ',f.destination) AS route, " +
            "       f.departure_time, " +
            "       SUM(s.is_booked) AS booked, " +
            "       COUNT(s.seat_id) AS total " +
            "FROM flights f " +
            "LEFT JOIN seats s ON f.flight_id = s.flight_id " +
            "WHERE f.status IN ('Scheduled','Delayed') " +
            "GROUP BY f.flight_id " +
            "ORDER BY f.departure_time";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                int booked = rs.getInt("booked");
                int total  = rs.getInt("total");
                String occ = total > 0
                    ? String.format("%.1f%%", booked * 100.0 / total)
                    : "N/A";
                rows.add(new Object[]{
                    rs.getString("flight_number"),
                    rs.getString("route"),
                    rs.getString("departure_time"),
                    booked, total, occ
                });
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return rows;
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    private int queryInt(String sql) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }

    private double queryDouble(String sql) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0.0;
    }
}
