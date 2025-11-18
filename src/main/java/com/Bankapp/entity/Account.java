package com.Bankapp.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "accounts")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long accountId;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User owner;

    @Column(nullable = false)
    private BigDecimal balance = BigDecimal.ZERO;

    private String accountType; // SAVINGS, CURRENT

    private Instant createdDate = Instant.now();

    private boolean closed = false;

    // 🔹 Default constructor
    public Account() {
    }

    // 🔹 Parameterized constructor
    public Account(Long accountId, User owner, BigDecimal balance, String accountType, Instant createdDate, boolean closed) {
        this.accountId = accountId;
        this.owner = owner;
        this.balance = balance;
        this.accountType = accountType;
        this.createdDate = createdDate;
        this.closed = closed;
    }

    // 🔹 Getters and Setters
    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public Instant getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public boolean isClosed() {
        return closed;
    }

    public void setClosed(boolean closed) {
        this.closed = closed;
    }
}
