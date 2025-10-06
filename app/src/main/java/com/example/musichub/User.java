package com.example.musichub;

public class User {

    String name, email, phoneNum, displayUrl, userId, dateOfBirth, country, password;

    public User() {    }
    public User(String name, String email, String phoneNum, String displayUrl, String userId, String dateOfBirth, String country, String password) {
        this.name = name;
        this.email = email;
        this.phoneNum = phoneNum;
        this.displayUrl = displayUrl;
        this.userId = userId;
        this.dateOfBirth = dateOfBirth;
        this.country = country;
        this.password =  password;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNum() {
        return phoneNum;
    }

    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum;
    }

    public String getDisplayUrl() {
        return displayUrl;
    }

    public void setDisplayUrl(String displayUrl) {
        this.displayUrl = displayUrl;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
}
