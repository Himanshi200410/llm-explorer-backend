package com.example.llm_explorer.response;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

// These classes map to the Gemini API's JSON structure.
// @JsonIgnoreProperties ignores any fields in the JSON that we don't define here.
@JsonIgnoreProperties(ignoreUnknown = true)
public class GeminiResponse {
    private List<GeminiCandidate> candidates;
    public List<GeminiCandidate> getCandidates() { return candidates; }
    public void setCandidates(List<GeminiCandidate> candidates) { this.candidates = candidates; }
}