package com.Bankapp.pojo;

public class userLogin {
    private String email;
    private String password;

    // Default constructor
    public userLogin() {
    }

    // Parameterized constructor
    public userLogin(String email, String password) {
        this.email = email;
        this.password = password;
    }

    // Getters and Setters
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
