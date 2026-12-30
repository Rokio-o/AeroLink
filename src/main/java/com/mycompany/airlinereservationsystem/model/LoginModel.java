package com.mycompany.airlinereservationsystem.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class LoginModel {
    private String username;
    private String password;

    // Stores the passenger_id of the last successfully authenticated passenger
    private int lastPassengerId = -1;

    public LoginModel(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // Hash password using SHA-256
    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                hexString.append(String.format("%02x", b));
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return password;
        }
    }

    /**
     * Validates login credentials.
     * @return "admin", "passenger", or null if invalid.
     */
    public String validateCredentials(String username, String password) {
        String hashedPassword = hashPassword(password);

        // Check admins table
        String adminQuery = "SELECT * FROM admins WHERE admin_username = ? AND admin_password = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(adminQuery)) {
            stmt.setString(1, username);
            stmt.setString(2, hashedPassword);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return "admin";
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Check passengers table by username OR email
        String passengerQuery = "SELECT passenger_id FROM passengers WHERE (username = ? OR email = ?) AND password = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(passengerQuery)) {
            stmt.setString(1, username);
            stmt.setString(2, username);
            stmt.setString(3, hashedPassword);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                lastPassengerId = rs.getInt("passenger_id");
                return "passenger";
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    /** Returns the passenger_id of the last successfully authenticated passenger, or -1. */
    public int getLastPassengerId() {
        return lastPassengerId;
    }

    // ── Getters / Setters ──────────────────────────────────────────────────────

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
