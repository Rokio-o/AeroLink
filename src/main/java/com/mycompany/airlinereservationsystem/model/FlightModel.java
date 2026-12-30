package com.mycompany.airlinereservationsystem.model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data-access layer for flights and aircraft tables.
 */
public class FlightModel {

    // ── Aircraft helpers ──────────────────────────────────────────────────────

    /** Returns list of [aircraftId, model] pairs for dropdowns. */
    public List<int[]> getAllAircraftIds() {
        List<int[]> list = new ArrayList<>();
        String sql = "SELECT aircraft_id, model FROM aircraft ORDER BY model";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                list.add(new int[]{ rs.getInt("aircraft_id") });
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    /** Returns ["id: model", ...] strings for a JComboBox. */
    public List<String> getAircraftOptions() {
        List<String> opts = new ArrayList<>();
        String sql = "SELECT aircraft_id, model FROM aircraft ORDER BY model";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                opts.add(rs.getInt("aircraft_id") + ": " + rs.getString("model"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return opts;
    }

    // ── Flight CRUD ───────────────────────────────────────────────────────────

    /** Returns all flights joined with aircraft model for the admin table. */
    public List<Flight> getAllFlights() {
        List<Flight> flights = new ArrayList<>();
        String sql = "SELECT f.*, a.model AS aircraft_model " +
                     "FROM flights f LEFT JOIN aircraft a ON f.aircraft_id = a.aircraft_id " +
                     "ORDER BY f.departure_time";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                flights.add(mapRow(rs));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return flights;
    }

    /**
     * Searches flights by origin, destination, and date portion of departure_time.
     * Any parameter may be null/"" to skip that filter.
     */
    public List<Flight> searchFlights(String origin, String destination, String date) {
        List<Flight> results = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
            "SELECT f.*, a.model AS aircraft_model " +
            "FROM flights f LEFT JOIN aircraft a ON f.aircraft_id = a.aircraft_id " +
            "WHERE f.status NOT IN ('Cancelled','Departed','Arrived')");

        List<String> params = new ArrayList<>();
        if (origin != null && !origin.isEmpty()) {
            sql.append(" AND f.origin LIKE ?");
            params.add("%" + origin + "%");
        }
        if (destination != null && !destination.isEmpty()) {
            sql.append(" AND f.destination LIKE ?");
            params.add("%" + destination + "%");
        }
        if (date != null && !date.isEmpty()) {
            sql.append(" AND DATE(f.departure_time) = ?");
            params.add(date);
        }
        sql.append(" ORDER BY f.departure_time");

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) stmt.setString(i + 1, params.get(i));
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) results.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return results;
    }

    public Flight getFlightById(int flightId) {
        String sql = "SELECT f.*, a.model AS aircraft_model " +
                     "FROM flights f LEFT JOIN aircraft a ON f.aircraft_id = a.aircraft_id " +
                     "WHERE f.flight_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, flightId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    /** Inserts a new flight. Returns the generated flight_id or -1 on failure. */
    public int addFlight(Flight f) {
        String sql = "INSERT INTO flights (flight_number, origin, destination, departure_time, " +
                     "arrival_time, aircraft_id, status, base_fare) VALUES (?,?,?,?,?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, f.getFlightNumber());
            stmt.setString(2, f.getOrigin());
            stmt.setString(3, f.getDestination());
            stmt.setString(4, f.getDepartureTime());
            stmt.setString(5, f.getArrivalTime());
            stmt.setInt(6, f.getAircraftId());
            stmt.setString(7, f.getStatus());
            stmt.setDouble(8, f.getBaseFare());
            if (stmt.executeUpdate() > 0) {
                ResultSet keys = stmt.getGeneratedKeys();
                if (keys.next()) return keys.getInt(1);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return -1;
    }

    /** Updates an existing flight row. Returns true on success. */
    public boolean updateFlight(Flight f) {
        String sql = "UPDATE flights SET flight_number=?, origin=?, destination=?, " +
                     "departure_time=?, arrival_time=?, aircraft_id=?, status=?, base_fare=? " +
                     "WHERE flight_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, f.getFlightNumber());
            stmt.setString(2, f.getOrigin());
            stmt.setString(3, f.getDestination());
            stmt.setString(4, f.getDepartureTime());
            stmt.setString(5, f.getArrivalTime());
            stmt.setInt(6, f.getAircraftId());
            stmt.setString(7, f.getStatus());
            stmt.setDouble(8, f.getBaseFare());
            stmt.setInt(9, f.getFlightId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    /** Deletes a flight by id. Returns true on success. */
    public boolean deleteFlight(int flightId) {
        String sql = "DELETE FROM flights WHERE flight_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, flightId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    // ── Seat generation ───────────────────────────────────────────────────────

    /**
     * Auto-generates Economy seat rows (A–F) for a newly added flight.
     * Derives row count from aircraft total_seats / 6.
     */
    public void generateSeatsForFlight(int flightId, int aircraftId) {
        String countSql = "SELECT total_seats FROM aircraft WHERE aircraft_id = ?";
        int totalSeats = 0;
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(countSql)) {
            stmt.setInt(1, aircraftId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) totalSeats = rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); }

        if (totalSeats == 0) return;
        int rows = (int) Math.ceil(totalSeats / 6.0);
        String ins = "INSERT IGNORE INTO seats (flight_id, seat_no, class) VALUES (?, ?, 'Economy')";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(ins)) {
            char[] cols = {'A','B','C','D','E','F'};
            for (int r = 1; r <= rows; r++) {
                for (char c : cols) {
                    stmt.setInt(1, flightId);
                    stmt.setString(2, r + String.valueOf(c));
                    stmt.addBatch();
                }
            }
            stmt.executeBatch();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // ── Mapping helper ────────────────────────────────────────────────────────

    private Flight mapRow(ResultSet rs) throws SQLException {
        return new Flight(
            rs.getInt("flight_id"),
            rs.getString("flight_number"),
            rs.getString("origin"),
            rs.getString("destination"),
            rs.getString("departure_time"),
            rs.getString("arrival_time"),
            rs.getInt("aircraft_id"),
            rs.getString("aircraft_model"),
            rs.getString("status"),
            rs.getDouble("base_fare")
        );
    }
}
