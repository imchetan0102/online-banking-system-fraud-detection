

package com.bank.online_banking.service;

import com.bank.online_banking.model.Transaction;
import com.bank.online_banking.model.User;
import com.bank.online_banking.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    // Save a new transaction
    public Transaction createTransaction(Double amount, String type, User user) {
        Transaction transaction = new Transaction();
        transaction.setAmount(amount);
        transaction.setTransactionType(type);
        transaction.setTimestamp(LocalDateTime.now());
        transaction.setStatus("NORMAL"); // Default status (we’ll add fraud rules later)
        transaction.setUser(user);

        return transactionRepository.save(transaction);
    }

    // Get transactions of a specific user
    public List<Transaction> getUserTransactions(User user) {
        return transactionRepository.findByUser(user);
    }

    // Get all transactions (for admin)
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }
}
