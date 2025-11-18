package com.Bankapp.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;

public class AddBeneficiaryDTO {
    private Long id;

    private Long userId;    // <-- Ye store hoga ki kis user ne add kiya

    private Long accountNumber;

    private Long confirmAccount;  // frontend confirm field

    private String holderName;
    private String bankName;
    private String nickname;
    private Long mobile;

    public AddBeneficiaryDTO() {}

    public AddBeneficiaryDTO(Long userId, Long accountNumber, String holderName, String bankName, String nickname, Long mobile) {
        this.userId = userId;
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.bankName = bankName;
        this.nickname = nickname;
        this.mobile = mobile;
    }

    // Getters & Setters


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(Long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public Long getConfirmAccount() {
        return confirmAccount;
    }

    public void setConfirmAccount(Long confirmAccount) {
        this.confirmAccount = confirmAccount;
    }

    public String getHolderName() {
        return holderName;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public Long getMobile() {
        return mobile;
    }

    public void setMobile(Long mobile) {
        this.mobile = mobile;
    }
}
