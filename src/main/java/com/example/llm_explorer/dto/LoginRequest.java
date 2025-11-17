package com.example.llm_explorer.dto;

// This class models the JSON for a user login:
// { "email": "john.doe@example.com", "password": "password123" }
public class LoginRequest {
    private String email;
    private String password;

    // --- Getters and Setters ---
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}