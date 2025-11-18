package com.Bankapp.service;

import com.Bankapp.entity.Account;
import com.Bankapp.entity.Transaction;
import com.Bankapp.repository.AccountRepository;
import com.Bankapp.repository.TransactionRepository;
import com.Bankapp.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Service
public class TransactionService {

    private final AccountRepository accountRepo;
    private final TransactionRepository txnRepo;
    private final UserRepository userRepo;

    public TransactionService(AccountRepository accountRepo, TransactionRepository txnRepo, UserRepository userRepo) {
        this.accountRepo = accountRepo;
        this.txnRepo = txnRepo;
        this.userRepo = userRepo;
    }

    @Transactional
    public Transaction transfer(Long fromAccId, Long toAccId, BigDecimal amount, String remarks) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0)
            throw new RuntimeException("Invalid amount");

        Account from = accountRepo.findById(fromAccId).orElseThrow();
        Account to = accountRepo.findById(toAccId).orElseThrow();

        if (from.getBalance().compareTo(amount) < 0)
            throw new RuntimeException("Insufficient funds");

        from.setBalance(from.getBalance().subtract(amount));
        to.setBalance(to.getBalance().add(amount));

        accountRepo.save(from);
        accountRepo.save(to);

        Transaction txn = new Transaction();
        txn.setFromAccount(from);
        txn.setToAccount(to);
        txn.setAmount(amount);
        txn.setType("TRANSFER");
        txn.setRemarks(remarks);
        txn.setTimestamp(Instant.now());

        return txnRepo.save(txn);
    }

    public Transaction deposit(Long accountId, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0)
            throw new RuntimeException("Invalid amount");

        Account acc = accountRepo.findById(accountId).orElseThrow();
        acc.setBalance(acc.getBalance().add(amount));
        accountRepo.save(acc);

        Transaction txn = new Transaction();
        txn.setToAccount(acc);
        txn.setAmount(amount);
        txn.setType("DEPOSIT");
        txn.setTimestamp(Instant.now());

        return txnRepo.save(txn);
    }

    public Transaction withdraw(Long accountId, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0)
            throw new RuntimeException("Invalid amount");

        Account acc = accountRepo.findById(accountId).orElseThrow();

        if (acc.getBalance().compareTo(amount) < 0)
            throw new RuntimeException("Insufficient funds");

        acc.setBalance(acc.getBalance().subtract(amount));
        accountRepo.save(acc);

        Transaction txn = new Transaction();
        txn.setFromAccount(acc);
        txn.setAmount(amount);
        txn.setType("WITHDRAW");
        txn.setTimestamp(Instant.now());

        return txnRepo.save(txn);
    }

    public List<Transaction> getTransactionsForAccountId(Long accountId) {
        if (accountId == null) {
            throw new RuntimeException("Account ID cannot be null");
        }
//        Account acc = accountRepo.findAccountDetailByUserId(userId).orElseThrow();
        List<Transaction> transaction = txnRepo.findAllTransactionsByAccountId(accountId);
        return transaction;
    }
}
