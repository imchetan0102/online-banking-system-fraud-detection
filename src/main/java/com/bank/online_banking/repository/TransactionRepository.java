
package com.bank.online_banking.repository;

import com.bank.online_banking.model.Transaction;
import com.bank.online_banking.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    // Fetch all transactions by a specific user
    List<Transaction> findByUser(User user);
}
