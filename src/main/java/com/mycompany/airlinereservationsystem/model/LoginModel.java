package com.mycompany.airlinereservationsystem.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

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
    
    // Log in validation method
    public boolean validateCredentials(String username, String password) {
        String query = "SELECT * FROM admins WHERE admin_username = ? AND admin_password = ?";
        try (Connection connection = DriverManager.getConnection(dbUrl, dbUser, dbPass);
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, username);
            statement.setString(2, password);

            ResultSet resultSet = statement.executeQuery();
            return resultSet.next(); // Returns true if a match is found
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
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
