package com.example.llm_explorer.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class OpenRouterChoice {
    private OpenRouterMessage message;
    public OpenRouterMessage getMessage() { return message; }
    public void setMessage(OpenRouterMessage message) { this.message = message; }
}