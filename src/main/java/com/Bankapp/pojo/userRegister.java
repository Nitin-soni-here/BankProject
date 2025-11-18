package com.Bankapp.pojo;

public class userRegister{
    private String email;

    private String name;

    private String passwordHash;

    private String role; // ROLE_USER, ROLE_ADMIN

    private String status;

    private long mobileNumber;

    private String inviteCode;

    private String accountType;
    // Default constructor
    public userRegister() {
    }

    // Parameterized constructor


    public userRegister(String email, String name, String passwordHash, String role, String status,long mobileNumber, String inviteCode, String accountType) {
        this.email = email;
        this.name = name;
        this.passwordHash = passwordHash;
        this.role = role;
        this.status = status;
        this.mobileNumber=mobileNumber;
        this.inviteCode=inviteCode;
        this.accountType=accountType;
    }

    // Getters and Setters

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public long getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(long mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getInviteCode() {
        return inviteCode;
    }

    public void setInviteCode(String inviteCode) {
        this.inviteCode = inviteCode;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }
}
