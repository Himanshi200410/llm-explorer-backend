package com.example.llm_explorer.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class OpenRouterMessage {
    private String content;
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}