
package com.mycompany.airlinereservationsystem.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RegisterModel {
    private String name;
    private int age;
    private String birthdate;
    private String gender;
    private String address;
    private int contactNum;
    private String email;

    public RegisterModel(String name, String birthdate, String gender, String address, String email, int age, int contactNum) {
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

    public boolean registerUser(String username, String password) {
        String sql = "INSERT INTO admins (name, age, birth_month, birth_day, birth_year, gender, address, contactNum, email, username, password) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = getConnection()) {
            if (conn == null) return false;

            String[] birthParts = birthdate.split("-"); // Format: yyyy-MM-dd
            String year = birthParts[0];
            String month = birthParts[1];
            String day = birthParts[2];

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, name);
            stmt.setInt(2, age);
            stmt.setString(3, month);
            stmt.setString(4, day);
            stmt.setString(5, year);
            stmt.setString(6, gender);
            stmt.setString(7, address);
            stmt.setInt(8, contactNum);
            stmt.setString(9, email);
            stmt.setString(10, username);
            stmt.setString(11, password);

            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    
    // Setters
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














