package com.example.llm_explorer.service;

import com.example.llm_explorer.User;
import com.example.llm_explorer.UserRepository;
import com.example.llm_explorer.dto.LoginRequest; // <-- IMPORT
import com.example.llm_explorer.dto.RegistrationRequest;
import com.example.llm_explorer.util.JwtUtil; // <-- IMPORT
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional; // <-- IMPORT

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil; // <-- INJECT JWT UTIL

    @Autowired
    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil; // <-- ASSIGN
    }

    public User registerNewUser(RegistrationRequest registrationRequest) {
        if (userRepository.findByEmail(registrationRequest.getEmail()).isPresent()) {
            return null;
        }
        User newUser = new User();
        newUser.setName(registrationRequest.getName());
        newUser.setEmail(registrationRequest.getEmail());
        newUser.setPassword(passwordEncoder.encode(registrationRequest.getPassword()));
        return userRepository.save(newUser);
    }

    // --- ADD THIS NEW METHOD ---
    public String loginUser(LoginRequest loginRequest) {
        // Find the user by their email
        Optional<User> userOptional = userRepository.findByEmail(loginRequest.getEmail());

        // Check if user exists and if the password matches
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            if (passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
                // If credentials are correct, generate and return a JWT
                return jwtUtil.generateToken(user);
            }
        }

        // If user not found or password doesn't match, return null
        return null;
    }
}