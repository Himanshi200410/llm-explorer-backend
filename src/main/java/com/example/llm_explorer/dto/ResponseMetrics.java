package com.example.llm_explorer.dto;

public class ResponseMetrics {
    private String text;
    private Long responseTime; // in milliseconds
    private Integer wordCount;
    private Integer charCount;

    public ResponseMetrics() {}

    public ResponseMetrics(String text, Long responseTime, Integer wordCount, Integer charCount) {
        this.text = text;
        this.responseTime = responseTime;
        this.wordCount = wordCount;
        this.charCount = charCount;
    }

    // Getters and Setters
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public Long getResponseTime() { return responseTime; }
    public void setResponseTime(Long responseTime) { this.responseTime = responseTime; }

    public Integer getWordCount() { return wordCount; }
    public void setWordCount(Integer wordCount) { this.wordCount = wordCount; }

    public Integer getCharCount() { return charCount; }
    public void setCharCount(Integer charCount) { this.charCount = charCount; }
}