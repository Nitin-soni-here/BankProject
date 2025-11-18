package com.Bankapp.pojo;

import java.math.BigDecimal;

public class userTransferMoney {


private Long toAccountId;
private BigDecimal amount;
private String remarks;


    // 🔹 Default constructor
    public userTransferMoney() {
    }

    // 🔹 Parameterized constructor
    public userTransferMoney( Long toAccountId, BigDecimal amount, String remarks) {

        this.toAccountId = toAccountId;
        this.amount = amount;
        this.remarks = remarks;
    }

    // 🔹 Getters and Setters
    public Long getToAccountId() {
        return toAccountId;
    }

    public void setToAccountId(Long toAccountId) {
        this.toAccountId = toAccountId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
