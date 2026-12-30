package com.mycompany.airlinereservationsystem.model;

import java.sql.*;

/**
 * Data-access layer for the passengers table (profile read/update).
 */
public class PassengerModel {

    /**
     * Fetches a passenger row by passenger_id.
     * Returns a String[] with:
     *   [0] username, [1] full_name, [2] email, [3] phone,
     *   [4] birthdate, [5] age, [6] gender, [7] address
     * Returns null if not found.
     */
    public String[] getPassengerById(int passengerId) {
        String sql = "SELECT username, full_name, email, phone, birthdate, age, gender, address " +
                     "FROM passengers WHERE passenger_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, passengerId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new String[]{
                    rs.getString("username"),
                    rs.getString("full_name"),
                    rs.getString("email"),
                    rs.getString("phone")     != null ? rs.getString("phone")     : "",
                    rs.getString("birthdate") != null ? rs.getString("birthdate") : "",
                    rs.getString("age")       != null ? rs.getString("age")       : "",
                    rs.getString("gender")    != null ? rs.getString("gender")    : "",
                    rs.getString("address")   != null ? rs.getString("address")   : ""
                };
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    /**
     * Updates the editable fields: full_name, email, phone, address.
     * Returns true on success.
     */
    public boolean updatePassenger(int passengerId, String fullName,
                                   String email, String phone, String address) {
        String sql = "UPDATE passengers SET full_name=?, email=?, phone=?, address=? " +
                     "WHERE passenger_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, fullName);
            stmt.setString(2, email);
            stmt.setString(3, phone);
            stmt.setString(4, address);
            stmt.setInt(5, passengerId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    /**
     * Checks whether an email is already taken by a *different* passenger.
     */
    public boolean isEmailTakenByOther(String email, int excludePassengerId) {
        String sql = "SELECT COUNT(*) FROM passengers WHERE email=? AND passenger_id <> ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            stmt.setInt(2, excludePassengerId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return rs.getInt(1) > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }
}
