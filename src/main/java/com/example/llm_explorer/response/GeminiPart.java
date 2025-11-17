package com.example.llm_explorer.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GeminiPart {
    private String text;
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
}