package com.example.llm_explorer.response;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

// These classes map to OpenRouter's JSON structure.
@JsonIgnoreProperties(ignoreUnknown = true)
public class OpenRouterResponse {
    private List<OpenRouterChoice> choices;
    public List<OpenRouterChoice> getChoices() { return choices; }
    public void setChoices(List<OpenRouterChoice> choices) { this.choices = choices; }
}