package com.example.llm_explorer.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GeminiCandidate {
    private GeminiContent content;
    public GeminiContent getContent() { return content; }
    public void setContent(GeminiContent content) { this.content = content; }
}