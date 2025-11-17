package com.example.llm_explorer.response;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GeminiContent {
    private List<GeminiPart> parts;
    public List<GeminiPart> getParts() { return parts; }
    public void setParts(List<GeminiPart> parts) { this.parts = parts; }
}