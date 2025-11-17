package com.example.llm_explorer.dto;

import java.time.LocalDateTime;

// This class defines the structure of the response we send back.
// It's good practice to use a DTO for responses to control what data is exposed.
public class PromptResponseDto {
    private Long id;
    private String prompt;
    private String geminiResponse;
    private String cohereResponse;
    private String openRouterResponse;
    private LocalDateTime createdAt;

    // Metrics for Gemini
    private Long geminiResponseTime;
    private Integer geminiWordCount;
    private Integer geminiCharCount;

    // Metrics for Cohere
    private Long cohereResponseTime;
    private Integer cohereWordCount;
    private Integer cohereCharCount;

    // Metrics for OpenRouter
    private Long openRouterResponseTime;
    private Integer openRouterWordCount;
    private Integer openRouterCharCount;

    // Favorite
    private Boolean isFavorite;

    // --- Getters and Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getPrompt() { return prompt; }
    public void setPrompt(String prompt) { this.prompt = prompt; }
    public String getGeminiResponse() { return geminiResponse; }
    public void setGeminiResponse(String geminiResponse) { this.geminiResponse = geminiResponse; }
    public String getCohereResponse() { return cohereResponse; }
    public void setCohereResponse(String cohereResponse) { this.cohereResponse = cohereResponse; }
    public String getOpenRouterResponse() { return openRouterResponse; }
    public void setOpenRouterResponse(String openRouterResponse) { this.openRouterResponse = openRouterResponse; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    // Gemini Metrics
    public Long getGeminiResponseTime() { return geminiResponseTime; }
    public void setGeminiResponseTime(Long geminiResponseTime) { this.geminiResponseTime = geminiResponseTime; }
    public Integer getGeminiWordCount() { return geminiWordCount; }
    public void setGeminiWordCount(Integer geminiWordCount) { this.geminiWordCount = geminiWordCount; }
    public Integer getGeminiCharCount() { return geminiCharCount; }
    public void setGeminiCharCount(Integer geminiCharCount) { this.geminiCharCount = geminiCharCount; }

    // Cohere Metrics
    public Long getCohereResponseTime() { return cohereResponseTime; }
    public void setCohereResponseTime(Long cohereResponseTime) { this.cohereResponseTime = cohereResponseTime; }
    public Integer getCohereWordCount() { return cohereWordCount; }
    public void setCohereWordCount(Integer cohereWordCount) { this.cohereWordCount = cohereWordCount; }
    public Integer getCohereCharCount() { return cohereCharCount; }
    public void setCohereCharCount(Integer cohereCharCount) { this.cohereCharCount = cohereCharCount; }

    // OpenRouter Metrics
    public Long getOpenRouterResponseTime() { return openRouterResponseTime; }
    public void setOpenRouterResponseTime(Long openRouterResponseTime) { this.openRouterResponseTime = openRouterResponseTime; }
    public Integer getOpenRouterWordCount() { return openRouterWordCount; }
    public void setOpenRouterWordCount(Integer openRouterWordCount) { this.openRouterWordCount = openRouterWordCount; }
    public Integer getOpenRouterCharCount() { return openRouterCharCount; }
    public void setOpenRouterCharCount(Integer openRouterCharCount) { this.openRouterCharCount = openRouterCharCount; }

    // Favorite
    public Boolean getIsFavorite() { return isFavorite; }
    public void setIsFavorite(Boolean isFavorite) { this.isFavorite = isFavorite; }
}