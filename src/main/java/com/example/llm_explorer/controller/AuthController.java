package com.example.llm_explorer.controller;

import com.example.llm_explorer.User;
import com.example.llm_explorer.dto.LoginRequest; // <-- IMPORT
import com.example.llm_explorer.dto.LoginResponse; // <-- IMPORT
import com.example.llm_explorer.dto.RegistrationRequest;
import com.example.llm_explorer.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    // ... authService injection remains the same ...
    private final AuthService authService;

    @Autowired
    public AuthController(AuthService authService) {
        this.authService = authService;
    }


    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody RegistrationRequest registrationRequest) {
        User registeredUser = authService.registerNewUser(registrationRequest);
        if (registeredUser != null) {
            return ResponseEntity.ok("User registered successfully!");
        } else {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email is already in use.");
        }
    }

    // --- ADD THIS NEW ENDPOINT ---
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginRequest loginRequest) {
        String token = authService.loginUser(loginRequest);

        if (token != null) {
            // If login is successful, return the token in the response
            return ResponseEntity.ok(new LoginResponse(token, loginRequest.getEmail()));
        } else {
            // If login fails, return a 401 Unauthorized status
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid email or password.");
        }
    }
}