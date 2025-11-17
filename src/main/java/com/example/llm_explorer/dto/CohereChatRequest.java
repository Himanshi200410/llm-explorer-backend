package com.example.llm_explorer.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CohereChatRequest {
    private String model;
    private List<CohereRequestMessage> messages;

    // use JsonProperty to guarantee the exact JSON key
    @JsonProperty("max_tokens")
    private Integer maxTokens;

    private Double temperature;

    // No-arg constructor for Jackson
    public CohereChatRequest() {}

    public CohereChatRequest(String model, List<CohereRequestMessage> messages, Integer maxTokens, Double temperature) {
        this.model = model;
        this.messages = messages;
        this.maxTokens = maxTokens;
        this.temperature = temperature;
    }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public List<CohereRequestMessage> getMessages() { return messages; }
    public void setMessages(List<CohereRequestMessage> messages) { this.messages = messages; }

    public Integer getMaxTokens() { return maxTokens; }
    public void setMaxTokens(Integer maxTokens) { this.maxTokens = maxTokens; }

    public Double getTemperature() { return temperature; }
    public void setTemperature(Double temperature) { this.temperature = temperature; }
}
