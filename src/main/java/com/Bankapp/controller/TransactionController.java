package com.Bankapp.controller;

import com.Bankapp.SessionManager.SessionUtil;
import com.Bankapp.dto.AccountDTO;
import com.Bankapp.dto.TransferRequest;
import com.Bankapp.entity.Transaction;
import com.Bankapp.pojo.userTransferMoney;
import com.Bankapp.service.AccountService;
import com.Bankapp.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;

@Controller
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;
    private final AccountService accountService;
    @Autowired
    private SessionUtil sessionUtil;
    public TransactionController(TransactionService transactionService, AccountService accountService) {
        this.transactionService = transactionService;
        this.accountService = accountService;
    }

//    @PostMapping("/transfer")
//    public ResponseEntity<?> transfer(@RequestBody TransferRequest req) {
//        try {
//            Transaction txn = transactionService.transfer(
//                    req.getFromAccountId(),
//                    req.getToAccountId(),
//                    req.getAmount(),
//                    req.getRemarks()
//            );
//            return ResponseEntity.ok(txn);
//        } catch (RuntimeException e) {
//            return ResponseEntity.badRequest().body(e.getMessage());
//        }
//    }

    @PostMapping("/transfer")
    public String transfer(@ModelAttribute userTransferMoney transferMoney, Model model) {
        TransferRequest req = new TransferRequest();
       AccountDTO accountDTO= accountService.getAccountDetails(sessionUtil.getUserId());
        req.setFromAccountId(accountDTO.getAccountId());
        if(transferMoney.getToAccountId().equals(accountDTO.getAccountId())){
            model.addAttribute("error", "Transfer failed! You cannot transfer money to the same account.");
            model.addAttribute("transferRequest", new userTransferMoney());
            return "views/transfer";
        }
        req.setToAccountId(transferMoney.getToAccountId());
        req.setAmount(transferMoney.getAmount());
        req.setRemarks(transferMoney.getRemarks());
        try {
           transactionService.transfer(
                    req.getFromAccountId(),
                    req.getToAccountId(),
                    req.getAmount(),
                    req.getRemarks()
            );
            model.addAttribute("message", "Transfer successful! ");
        } catch (RuntimeException e) {
            model.addAttribute("error", "Transfer failed! " + e.getMessage());

        }
        model.addAttribute("transferRequest", new userTransferMoney());
        return "views/transfer";
    }

    @PostMapping("/deposit")
    public ResponseEntity<?> deposit(
            @RequestParam Long accountId,
            @RequestParam BigDecimal amount
    ) {
        try {
            Transaction txn = transactionService.deposit(accountId, amount);
            return ResponseEntity.ok(txn);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Withdraw money from an account
    @PostMapping("/withdraw")
    public ResponseEntity<?> withdraw(
            @RequestParam Long accountId,
            @RequestParam BigDecimal amount
    ) {
        try {
            Transaction txn = transactionService.withdraw(accountId, amount);
            return ResponseEntity.ok(txn);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
