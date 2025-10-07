

package com.bank.online_banking.model;

import jakarta.persistence.*;
        import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;

    private String transactionType; // e.g. DEBIT, CREDIT

    private LocalDateTime timestamp;

    private String status; // NORMAL or FLAGGED (for fraud detection later)

    // Link to User who made the transaction
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // --- Constructors ---
    public Transaction() {}

    public Transaction(Double amount, String transactionType, LocalDateTime timestamp, String status, User user) {
        this.amount = amount;
        this.transactionType = transactionType;
        this.timestamp = timestamp;
        this.status = status;
        this.user = user;
    }

    // --- Getters & Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public String getTransactionType() { return transactionType; }
    public void setTransactionType(String transactionType) { this.transactionType = transactionType; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}
