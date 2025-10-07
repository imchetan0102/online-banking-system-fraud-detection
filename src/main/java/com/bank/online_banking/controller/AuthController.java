

package com.bank.online_banking.controller;

import com.bank.online_banking.dto.AuthRequest;
import com.bank.online_banking.security.JwtUtil;
import com.bank.online_banking.service.CustomUserDetailsService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import com.bank.online_banking.model.User;  // make sure this is your User class

import java.util.HashMap;
import java.util.Map;


@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Autowired
    private JwtUtil jwtUtil;

    // Login endpoint
//    @PostMapping("/login")
//    public String login(@RequestBody AuthRequest authRequest) throws Exception {
//        try {
//            // Authenticate user
//            authenticationManager.authenticate(
//                    new UsernamePasswordAuthenticationToken(authRequest.getEmail(), authRequest.getPassword())
//            //new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
//
//            );
//        } catch (Exception e) {
//            throw new Exception("Invalid username or password");
//        }
//
//        // Load user details
//        final UserDetails userDetails = userDetailsService.loadUserByUsername(authRequest.getEmail());
//
//        // Generate JWT token
//        final String token = jwtUtil.generateToken(userDetails);
//
//        return token; // return JWT token as response
//
//        // Register endpoint
//
//    }




    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody @Valid AuthRequest authRequest) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authRequest.getEmail(), authRequest.getPassword())
            );
        } catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid email or password");
        }

        final UserDetails userDetails = userDetailsService.loadUserByUsername(authRequest.getEmail());
        final String token = jwtUtil.generateToken(userDetails);

        Map<String, String> response = new HashMap<>();
        response.put("token", token);
        return ResponseEntity.ok(response);
    }









    @PostMapping("/register")
    public String register(@RequestBody User user) {
        userDetailsService.saveUser(user); // implement saveUser in your service
        return "User registered successfully!";
    }
}

