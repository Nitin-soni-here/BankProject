package com.Bankapp.controller;

import com.Bankapp.SessionManager.SessionUtil;
import com.Bankapp.dto.AccountDTO;
import com.Bankapp.dto.AddBeneficiaryDTO;
import com.Bankapp.entity.AddBeneficiary;
import com.Bankapp.entity.Transaction;
import com.Bankapp.entity.User;
import com.Bankapp.pojo.userLogin;
import com.Bankapp.pojo.userRegister;
import com.Bankapp.pojo.userTransferMoney;
import com.Bankapp.repository.AddBeneficiaryRepository;
import com.Bankapp.service.AccountService;
import com.Bankapp.service.TransactionService;
import com.Bankapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;
    private final AccountService accountService;
    private final TransactionService transactionService;
    private final AddBeneficiaryRepository repo;

    @Autowired
    private SessionUtil sessionUtil;
    AccountDTO accountDTO;
    Long userId;

    @Autowired
    private BCryptPasswordEncoder encoder;

    public UserController(UserService service, AccountService accountService, TransactionService transactionService, AddBeneficiaryRepository repo) {
        this.service = service;
        this.accountService = accountService;
        this.transactionService = transactionService;
        this.repo = repo;
    }


    @GetMapping("/register")
    public String showRegister(@ModelAttribute("user") userRegister user) {
        System.out.println(user);
        return "views/register";
    }

    @GetMapping("/login")
    public String showlogin(@ModelAttribute("loginRequest") userLogin loginRequest) {
        System.out.println(loginRequest);
        return "views/login";
    }

    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        CardGenerateDigits cardGenerateDigits=new CardGenerateDigits();
        userId = sessionUtil.getUserId();
       User user=service.getById(userId);
        CardGenerateDigits generator = new CardGenerateDigits();

        String cardNumber = generator.generateCardNumber();
        String cvv = generator.generateCvvNumber();
        accountDTO=accountService.getAccountDetails(userId);
       model.addAttribute("userName",user.getName());
       model.addAttribute("userEmail",user.getEmail());
       model.addAttribute("accountType",accountDTO.getAccountType());
       model.addAttribute("createdDate",accountDTO.getCreatedDate());
       model.addAttribute("status",user.getStatus());
       model.addAttribute("account",accountDTO);
       model.addAttribute("cardNumber",cardNumber);
       model.addAttribute("cvv",cvv);
        return "views/dashboard";
    }

    @GetMapping("/transfer")
    public String showtransfer(@ModelAttribute("transferRequest") userTransferMoney transferRequest) {
        System.out.println(transferRequest);
        return "views/transfer";
    }

    @GetMapping("/transactions")
    public String showtransaction(Model model) {
        Long AccountId=accountDTO.getAccountId();
        List<Transaction> transactions=transactionService.getTransactionsForAccountId(AccountId);
        model.addAttribute("transactions",transactions);
        return "views/transactions";
    }
    @GetMapping("/contact")
    public String addContact(@ModelAttribute ("beneficiary") AddBeneficiaryDTO beneficiary,Model model) {
        System.out.println(beneficiary.getAccountNumber());
        // Fetch beneficiary list
        List<AddBeneficiary> list = repo.findByUserId(userId);

        model.addAttribute("contacts", list);
        System.out.println("list batao"+list);

        return "views/contact";
    }

    @PostMapping("/register")
//    public ResponseEntity<?> registerUser(@RequestBody User user) {
    public String registerUser(@ModelAttribute userRegister user) {
        try {
            User newUser = new User();
            newUser.setName(user.getName());
            newUser.setEmail(user.getEmail());
            newUser.setPasswordHash(encoder.encode(user.getPasswordHash()));

            User saved = service.registerUser(newUser);
            System.out.println(saved);
//            return "register";
            return "redirect:/api/users/login";
        } catch (RuntimeException e) {
            return "views/register";
        }
    }

    @GetMapping
    public ResponseEntity<?> getAllUsers() {
        try {
            List<User> users = service.getAllUsers();
            return ResponseEntity.ok(users);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error fetching users: " + e.getMessage());
        }
    }
}
