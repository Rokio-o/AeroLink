package com.mycompany.airlinereservationsystem.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class LoginModel {
    private String username;
    private String password;
    private final String dbUrl = "jdbc:mysql://localhost:3306/aerolink";
    private final String dbUser = "root";
    private final String dbPass = "05181267@Sql";
    
    public LoginModel (String username, String password) {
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
            return password; // Fallback to plain text if hashing fails
        }
    }

    // Log in validation method - returns role: "admin", "passenger", or null if invalid
    public String validateCredentials(String username, String password) {
        String hashedPassword = hashPassword(password);

        // First check admins table
        String adminQuery = "SELECT * FROM admins WHERE admin_username = ? AND admin_password = ?";
        try (Connection connection = DriverManager.getConnection(dbUrl, dbUser, dbPass);
             PreparedStatement statement = connection.prepareStatement(adminQuery)) {
            statement.setString(1, username);
            statement.setString(2, hashedPassword);

            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return "admin";
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Then check passengers table (using username)
        String passengerQuery = "SELECT * FROM passengers WHERE username = ? AND password = ?";
        try (Connection connection = DriverManager.getConnection(dbUrl, dbUser, dbPass);
             PreparedStatement statement = connection.prepareStatement(passengerQuery)) {
            statement.setString(1, username);
            statement.setString(2, hashedPassword);

            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return "passenger";
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null; // Invalid credentials
    }

   
    // Getters and setters
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getPasswrod() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
}
