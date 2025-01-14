
package com.mycompany.airlinereservationsystem.model;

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














