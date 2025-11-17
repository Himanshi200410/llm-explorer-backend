package com.example.llm_explorer.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List; // Still needed if you check for the old field for robustness

// These classes map to Cohere's JSON structure.
@JsonIgnoreProperties(ignoreUnknown = true)
public class CohereResponse {
    // New field for the Chat API response (Primary response field)
    private String text;

    // Keep the old field for backward compatibility/robustness if possible (optional)
    private List<CohereGeneration> generations;

    // --- Getters and Setters ---

    // New Getters/Setters for Chat API
    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    // Old Getters/Setters for Generate API
    public List<CohereGeneration> getGenerations() {
        return generations;
    }

    public void setGenerations(List<CohereGeneration> generations) {
        this.generations = generations;
    }
}