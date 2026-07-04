
package com.mycompany.airlinereservationsystem.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class RegisterModel {
    private String username;
    private String name;
    private int age;
    private String birthdate;
    private String gender;
    private String address;
    private int contactNum;
    private String email;

    public RegisterModel(String username, String name, String birthdate, String gender, String address, String email, int age, int contactNum) {
        this.username = username;
        this.name = name;
        this.birthdate = birthdate;
        this.gender = gender;
        this.address = address;
        this.email = email;
        this.age = age;
        this.contactNum = contactNum;
    }

    private Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/aerolink";
            String user = "root";
            String password = "05181267@Sql";
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Check if username already exists
    public boolean isUsernameTaken(String username) {
        String sql = "SELECT COUNT(*) FROM passengers WHERE username = ?";
        try (Connection conn = getConnection()) {
            if (conn == null) return true;
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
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

    public boolean registerUser(String password) {
        String hashedPassword = hashPassword(password);
        String sql = "INSERT INTO passengers (username, full_name, email, password, phone, age, birthdate, gender, address) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = getConnection()) {
            if (conn == null) return false;

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, name);
            stmt.setString(3, email);
            stmt.setString(4, hashedPassword);
            stmt.setString(5, String.valueOf(contactNum));
            stmt.setInt(6, age);
            stmt.setString(7, birthdate);
            stmt.setString(8, gender);
            stmt.setString(9, address);

            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    
    // Setters
    public void setUsername(String username) {
        this.username = username;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBirthdate(String birthdate) {
        this.birthdate = birthdate;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setContactNum (int contactNum) {
        this.contactNum = contactNum;
    }


    // Getters
    public String getUsername() {
        return username;
    }

    public String getName() {
        return name;
    }

    public String getBirthdate() {
        return birthdate;
    }

    public String getGender() {
        return gender;
    }

    public String getAddress() {
        return address;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }

    public int getContactNum() {
        return contactNum;
    }
    
}














