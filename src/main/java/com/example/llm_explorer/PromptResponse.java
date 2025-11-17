package com.example.llm_explorer;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne; // <-- IMPORT THIS
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
public class PromptResponse {
    // ... id, prompt, and response fields remain the same ...

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // --- ADD THIS NEW FIELD AND ANNOTATIONS ---
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    // -------------------------------------------

    @Column(nullable = false, columnDefinition = "TEXT")
    private String prompt;

    @Column(columnDefinition = "TEXT")
    private String geminiResponse;

    @Column(columnDefinition = "TEXT")
    private String cohereResponse;

    @Column(columnDefinition = "TEXT")
    private String openRouterResponse;

    @Column(nullable = false)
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

    // Favorite/Bookmark feature
    private Boolean isFavorite = false;

    // --- UPDATE THE CONSTRUCTORS ---
    public PromptResponse() {
        this.createdAt = LocalDateTime.now();
    }

    // This constructor now requires a User
    public PromptResponse(String prompt, User user) {
        this.prompt = prompt;
        this.user = user;
        this.createdAt = LocalDateTime.now();
    }

    // --- ADD GETTER AND SETTER FOR THE NEW FIELD ---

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
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
    // ... all other getters, setters, equals, hashCode remain the same ...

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

    // --- equals, hashCode, and toString for object comparison and logging ---
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PromptResponse that = (PromptResponse) o;
        return Objects.equals(id, that.id);
    }
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    @Override
    public String toString() {
        return "PromptResponse{" +
                "id=" + id +
                ", prompt='" + prompt + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}