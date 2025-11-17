package com.example.llm_explorer.dto;

// This class models the JSON for a new user registration:
// { "name": "John Doe", "email": "john.doe@example.com", "password": "password123" }
public class RegistrationRequest {
    private String name;
    private String email;
    private String password;

    // --- Getters and Setters ---
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}