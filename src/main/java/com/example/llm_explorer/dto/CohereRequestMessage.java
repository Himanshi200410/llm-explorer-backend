package com.example.llm_explorer.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CohereRequestMessage {
    private String role;
    private String content;

    // No-arg constructor for Jackson
    public CohereRequestMessage() {}

    public CohereRequestMessage(String role, String content) {
        this.role = role;
        this.content = content;
    }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}
