//package com.bank.online_banking.service;
//
//
//import org.springframework.stereotype.Service;
//import com.bank.online_banking.repository.UserRepository;
//import com.bank.online_banking.model.User;
//import java.util.List;
//import java.util.Optional;
//
//@Service
//public class UserService {
//    private final UserRepository repo;
//    public UserService(UserRepository repo) { this.repo = repo; }
//
//    public User create(User user) { return repo.save(user); }
//    public Optional<User> getById(Long id) { return repo.findById(id); }
//    public List<User> getAll() { return repo.findAll(); }
//}




package com.bank.online_banking.service;

import com.bank.online_banking.dto.UserUpdateRequest;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.bank.online_banking.model.User;
import com.bank.online_banking.repository.UserRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.bank.online_banking.dto.UserRequest;
import com .bank.online_banking.dto.UserResponse;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();


    public UserService(UserRepository userRepository) {

        this.userRepository = userRepository;
    }

//    public User create(User user) {
//        // Validate required fields
//        if (user.getEmail() == null || user.getName() == null || user.getPassword() == null) {
//            throw new IllegalArgumentException("Name, email, and password cannot be null");
//        }
//        // Default balance if null
//        if (user.getBalance() == null) user.setBalance(java.math.BigDecimal.ZERO);
//        return userRepository.save(user);
//    }

//    public Optional<User> getById(Long id) {
//        return userRepository.findById(id);
//    }
//
//    public List<User> getAll() {
//        return userRepository.findAll();
//    }




//    -------------------------------------new updated code with requesta nd reponse ---------------------------
    // Create new user
//    public UserResponse create(UserRequest userRequest) {
//        // 1️⃣ Convert UserRequest -> User
//        User user = new User();
//        user.setName(userRequest.getName());
//        user.setEmail(userRequest.getEmail());
//        user.setPassword(userRequest.getPassword());
//
//        // 2️⃣ Save User
//        User savedUser = userRepository.save(user);
//
//        // 3️⃣ Convert User -> UserResponse
//        return mapToResponse(savedUser);
//    }
//    // Get user by ID
//    public UserResponse getById(Long id) {
//        return userRepository.findById(id)
//                .map(this::mapToResponse)
//                .orElse(null);
//    }
//
//    // Get all users
//    public List<UserResponse> getAll() {
//        return userRepository.findAll()
//                .stream()
//                .map(this::mapToResponse)
//                .collect(Collectors.toList());
//    }

    // Helper: map User -> UserResponse
//    private UserResponse mapToResponse(User user) {
//        UserResponse response = new UserResponse();
//        response.setId(user.getId());
//        response.setName(user.getName());
//        response.setEmail(user.getEmail());
//        response.setBalance(user.getBalance());
//        return response;
//    }




//    ----------------------------------  password hashing ---------------------------

    // Create new user with password hashing
    public UserResponse create(UserRequest userRequest) {

        if (userRepository.existsByEmail(userRequest.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already in use");
        }
        User user = new User();
        user.setName(userRequest.getName());
        user.setEmail(userRequest.getEmail());

        // Hash the password before saving
        user.setPassword(passwordEncoder.encode(userRequest.getPassword()));

        User savedUser = userRepository.save(user);
        return mapToResponse(savedUser);
    }

    // Get user by ID -  throws 404 if not found
//    public UserResponse getById(Long id) {
//        return userRepository.findById(id)
//                .map(this::mapToResponse)
//                .orElse(null);
//    }
    public UserResponse getById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        return mapToResponse(user);
    }


    // Get all users
    public List<UserResponse> getAll() {
        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public UserResponse update(Long id, UserUpdateRequest req) {
        return userRepository.findById(id)
                .map(user -> {
                    // If email changed, ensure uniqueness
                    if (!user.getEmail().equals(req.getEmail()) && userRepository.existsByEmail(req.getEmail())) {
                        throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already in use");
                    }

                    user.setName(req.getName());
                    user.setEmail(req.getEmail());

                    // If password provided (not null and not blank), hash & update
                    if (req.getPassword() != null && !req.getPassword().isBlank()) {
                        user.setPassword(passwordEncoder.encode(req.getPassword()));
                    }

                    User updated = userRepository.save(user);
                    return mapToResponse(updated);
                })
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }



    // Delete user by id
    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }
        userRepository.deleteById(id);
    }








    // Helper method: map User -> UserResponse
    private UserResponse mapToResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setBalance(user.getBalance());
        return response;
    }






}
