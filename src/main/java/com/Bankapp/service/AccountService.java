package com.Bankapp.service;

import com.Bankapp.dto.AccountDTO;
import com.Bankapp.entity.Account;
import com.Bankapp.entity.User;
import com.Bankapp.repository.AccountRepository;
import com.Bankapp.repository.UserRepository;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class AccountService {

    private final AccountRepository accountRepo;
    private final UserRepository userRepo;

    public AccountService(AccountRepository accountRepo, UserRepository userRepo) {
        this.accountRepo = accountRepo;
        this.userRepo = userRepo;
    }

    /**
     * Create a new account for an existing user
     */
    public Account createAccount(Long userId, String accountType) {
        if (userId == null || accountType == null || accountType.trim().isEmpty()) {
            throw new RuntimeException("User ID and Account Type are required");
        }

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));

        Account acc = new Account();
        acc.setOwner(user);
        acc.setAccountType(accountType.toUpperCase()); // normalize to SAVINGS/CURRENT etc.
        acc.setBalance(BigDecimal.ZERO);

        return accountRepo.save(acc);
    }

    /**
     * Fetch an account by its ID
     */
    public Account getAccount(Long id) {
        if (id == null) {
            throw new RuntimeException("Account ID cannot be null");
        }

        return accountRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with ID: " + id));
    }
    public AccountDTO getAccountDetails(Long id) {
        if (id == null) {
            throw new RuntimeException("Account ID cannot be null");
        }

        Account account= accountRepo.findAccountDetailByUserId(id)
                .orElseThrow(() -> new RuntimeException("Account not found with ID: " + id));
        AccountDTO accountDTO=new AccountDTO();
        accountDTO.setAccountId(account.getAccountId());
        accountDTO.setAccountType(account.getAccountType());
        accountDTO.setBalance(account.getBalance());
        accountDTO.setCreatedDate(account.getCreatedDate());
        return accountDTO;
    }

}
