////package com.bank.online_banking.model;
////import java.math.BigDecimal;
////import jakarta.persistence.*;
////import lombok.*;  // ✅ Lombok
////@Entity
////@Table(name = "users")
////@Data
////@NoArgsConstructor
////@AllArgsConstructor
////public class User {
////    @Id
////    @GeneratedValue(strategy = GenerationType.IDENTITY)
////    private Long id;
////
////    @Column(nullable = false)
////    private String name;
////
////    @Column(nullable = false, unique = true)
////    private String email;
////
////    public String getEmail() {
////        return email;
////    }
////    public void setEmail(String email) {
////        this.email = email;
////    }
////
////    @Column(nullable = false)
////    private String password;
////
////
////    @Column(nullable = false)
////    private BigDecimal balance = BigDecimal.ZERO;
////}
//
//
//
//
//
//package com.bank.online_banking.model;
//
//import java.math.BigDecimal;
//import jakarta.persistence.*;
//
//import jakarta.validation.constraints.Email;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.Size;
//
//
//@Entity
//@Table(name = "users")
//// @Data // You can remove @Data if using manual getters/setters
//public class User {
//
//
//
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//
//    @NotBlank(message = "Name is required")
//    @Column(nullable = false)
//    private String name;
//
//    @NotBlank(message = "Email is required")
//    @Email(message = "Email should be valid")
//    @Column(nullable = false, unique = true)
//    private String email;
//
//    @NotBlank(message = "Password is required")
//    @Size(min = 5, message = "Password must be at least 5 characters long")
//    @Column(nullable = false)
//    private String password;
//
////    @Column(nullable = false)
////    private String name;
////
////    @Column(nullable = false, unique = true)
////    private String email;
////
////    @Column(nullable = false)
////    private String password;
//
//    @Column(nullable = false)
//    private BigDecimal balance = BigDecimal.ZERO;
//
//    @PrePersist
//    public void prePersist() {
//        if (balance == null) balance = BigDecimal.ZERO;
//    }
//
//    // --- Add getters and setters below ---
//
//    public Long getId() { return id; }
//    public void setId(Long id) { this.id = id; }
//
//    public String getName() { return name; }
//    public void setName(String name) { this.name = name; }
//
//    public String getEmail() { return email; }
//    public void setEmail(String email) { this.email = email; }
//
//    public String getPassword() { return password; }
//    public void setPassword(String password) { this.password = password; }
//
//    public BigDecimal getBalance() { return balance; }
//    public void setBalance(BigDecimal balance) { this.balance = balance; }
//}









//
//package com.bank.online_banking.model;
//
//import java.math.BigDecimal;
//import jakarta.persistence.*;
//import jakarta.validation.constraints.Email;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.Size;
//
//@Entity
//@Table(name = "users")
//public class User {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @NotBlank(message = "Name is required")
//    @Column(nullable = false)
//    private String name;
//
//    @NotBlank(message = "Email is required")
//    @Email(message = "Email should be valid")
//    @Column(nullable = false, unique = true)
//    private String email;
//
//    @NotBlank(message = "Password is required")
//    @Size(min = 5, message = "Password must be at least 5 characters long")
//    @Column(nullable = false)
//    private String password;
//
//    @Column(nullable = false)
//    private BigDecimal balance = BigDecimal.ZERO;
//
//    // ✅ New field for role
//    @Column(nullable = false)
//    private String role = "USER"; // default role
//
//    @PrePersist
//    public void prePersist() {
//        if (balance == null) balance = BigDecimal.ZERO;
//        if (role == null) role = "USER"; // ensure role is set
//    }
//
//    // --- Getters and setters ---
//
//    public Long getId() { return id; }
//    public void setId(Long id) { this.id = id; }
//
//    public String getName() { return name; }
//    public void setName(String name) { this.name = name; }
//
//    public String getEmail() { return email; }
//    public void setEmail(String email) { this.email = email; }
//
//    public String getPassword() { return password; }
//    public void setPassword(String password) { this.password = password; }
//
//    public BigDecimal getBalance() { return balance; }
//    public void setBalance(BigDecimal balance) { this.balance = balance; }
//
//    public String getRole() { return role; }
//    public void setRole(String role) { this.role = role; }
//}













//---------------------------- 07 -Oct 25 -------------------------------------


package com.bank.online_banking.model;

import java.math.BigDecimal;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Entity
@Table(name = "users")
public class User {

    public enum Role {
        USER, ADMIN
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    @Column(nullable = false, unique = true)
    private String email;

    @NotBlank(message = "Username is required")
    @Email(message = "Username should be valid")
    @Column(nullable = false, unique = true)
    private String username;

    @NotBlank(message = "Password is required")
    @Size(min = 5, message = "Password must be at least 5 characters long")
    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private BigDecimal balance = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role = Role.USER;

    // --- Lifecycle hooks ---
    @PrePersist
    public void prePersist() {
        if (balance == null) balance = BigDecimal.ZERO;
        if (role == null) role = Role.USER;
        hashPassword();
    }

    // --- Password hashing ---
    private void hashPassword() {
        if (password != null && !password.startsWith("$2a$")) { // avoid re-hashing
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            password = encoder.encode(password);
        }
    }

    // --- Balance management ---
    public void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposit must be positive");
        }
        this.balance = this.balance.add(amount);
    }

    public void withdraw(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Withdrawal must be positive");
        }
        if (this.balance.compareTo(amount) < 0) {
            throw new IllegalArgumentException("Insufficient balance");
        }
        this.balance = this.balance.subtract(amount);
    }

    // --- Getters and Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) {
        this.password = password;
        hashPassword();
    }

    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    // --- Optional: toString (without password) ---
    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", balance=" + balance +
                ", role=" + role +
                '}';
    }
}








