package com.example.llm_explorer.dto;

// This class defines the structure of the incoming request JSON.
// It will look like: { "prompt": "What is Java?" }
public class PromptRequest {
    private String prompt;

    public String getPrompt() {
        return prompt;
    }

    public void setPrompt(String prompt) {
        this.prompt = prompt;
    }
}