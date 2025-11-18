package com.Bankapp.dto;

import com.Bankapp.entity.Account;

import java.math.BigDecimal;
import java.time.Instant;

public class TransactionDTO {

    private Long txnId;

    private Account toAccount;

    private Account fromAccount;

    private BigDecimal amount;

    private Instant timestamp = Instant.now();

    // 🔹 Default constructor
    public TransactionDTO() {
    }

    // 🔹 Parameterized constructor
    public TransactionDTO(Long txnId, Account toAccount, BigDecimal amount,
                           Instant timestamp,Account fromAccount) {
        this.txnId = txnId;
        this.toAccount = toAccount;
        this.amount = amount;
        this.timestamp = timestamp;
        this.fromAccount=fromAccount;
    }

    // 🔹 Getters and Setters
    public Long getTxnId() {
        return txnId;
    }

    public void setTxnId(Long txnId) {
        this.txnId = txnId;
    }

    public Account getToAccount() {
        return toAccount;
    }

    public void setToAccount(Account toAccount) {
        this.toAccount = toAccount;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }
    public Account getFromAccount() {
        return fromAccount;
    }
    public void setFromAccount(Account fromAccount) {
        this.fromAccount = fromAccount;
    }
}
