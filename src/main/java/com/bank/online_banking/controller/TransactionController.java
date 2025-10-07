//
//package com.bank.online_banking.controller;
//
//import com.bank.online_banking.model.Transaction;
//import com.bank.online_banking.model.User;
//import com.bank.online_banking.security.UserDetailsImpl;
//import com.bank.online_banking.service.TransactionService;
//import org.springframework.security.core.Authentication;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/transactions")
//public class TransactionController {
//
//    private final TransactionService transactionService;
//
//    public TransactionController(TransactionService transactionService) {
//        this.transactionService = transactionService;
//    }
//
//    // --- 1. Create a transaction (User) ---
//    @PostMapping
//    public Transaction createTransaction(
//            @RequestParam Double amount,
//            @RequestParam String type,
//            Authentication authentication) {
//
//        // Extract the logged-in user from authentication
//        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
//        User user = userDetails.getUser();
//
//        return transactionService.createTransaction(amount, type, user);
//    }
//
//    // --- 2. Get transactions of logged-in user ---
//    @GetMapping
//    public List<Transaction> getUserTransactions(Authentication authentication) {
//        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
//        User user = userDetails.getUser();
//
//        return transactionService.getUserTransactions(user);
//    }
//
//    // --- 3. Get ALL transactions (Admin only) ---
//    @GetMapping("/all")
//    public List<Transaction> getAllTransactions() {
//        return transactionService.getAllTransactions();
//    }
//}








package com.bank.online_banking.controller;

import com.bank.online_banking.model.Transaction;
import com.bank.online_banking.model.User;
import com.bank.online_banking.security.UserDetailsImpl;
import com.bank.online_banking.service.TransactionService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    // --- 1. Create a transaction (USER or ADMIN) ---
    @PostMapping
    @PreAuthorize("hasAuthority('USER') or hasAuthority('ADMIN')")
    public Transaction createTransaction(
            @RequestParam Double amount,
            @RequestParam String type,
            Authentication authentication) {

        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        User user = userDetails.getUser();

        return transactionService.createTransaction(amount, type, user);
    }

    // --- 2. Get transactions of logged-in user (USER or ADMIN) ---
    @GetMapping
    @PreAuthorize("hasAuthority('USER') or hasAuthority('ADMIN')")
    public List<Transaction> getUserTransactions(Authentication authentication) {
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        User user = userDetails.getUser();

        return transactionService.getUserTransactions(user);
    }

    // --- 3. Get ALL transactions (ADMIN only) ---


    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/all")
//    @PreAuthorize("hasAuthority('ADMIN')")
    public List<Transaction> getAllTransactions() {
        return transactionService.getAllTransactions();
    }
}
