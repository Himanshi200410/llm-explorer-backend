package com.example.llm_explorer.service;

import com.example.llm_explorer.PromptResponse;
import com.example.llm_explorer.PromptResponseRepository;
import com.example.llm_explorer.User;
import com.example.llm_explorer.response.CohereResponse;
import com.example.llm_explorer.response.GeminiResponse;
import com.example.llm_explorer.response.OpenRouterResponse;
import com.example.llm_explorer.dto.ResponseMetrics;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.ClientResponse;
import reactor.core.publisher.Mono;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.time.Duration;
import java.util.List;
import java.util.Map;

@Service
public class LlmService {
    public final PromptResponseRepository repository;
    private final WebClient webClient;

    @Value("${api.gemini.key}")
    private String geminiApiKey;

    @Value("${api.gemini.url}")
    private String geminiApiUrl;

    @Value("${api.cohere.key}")
    private String cohereApiKey;

    @Value("${api.cohere.url:https://api.cohere.com/v1/chat}")
    private String cohereApiUrl;

    @Value("${api.openrouter.key}")
    private String openRouterApiKey;

    @Value("${api.openrouter.url:https://openrouter.ai/api/v1/chat/completions}")
    private String openRouterApiUrl;

    private static final Duration PROVIDER_TIMEOUT = Duration.ofSeconds(50);
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Autowired
    public LlmService(PromptResponseRepository repository, WebClient.Builder webClientBuilder) {
        this.repository = repository;
        this.webClient = webClientBuilder.build();
    }

    public PromptResponse processPrompt(String prompt, User user) {
        if (prompt == null || prompt.trim().isEmpty()) {
            throw new IllegalArgumentException("Prompt cannot be null or empty.");
        }
        prompt = prompt.trim();

        System.out.println("Processing prompt for user: " + user.getEmail());

        Mono<ResponseMetrics> geminiMono = callGemini(prompt)
                .timeout(PROVIDER_TIMEOUT)
                .onErrorResume(e -> {
                    System.err.println("Gemini pipeline error: " + e.getMessage());
                    return Mono.just(new ResponseMetrics("Error calling Gemini API.", 0L, 0, 0));
                });

        Mono<ResponseMetrics> cohereMono = callCohere(prompt)
                .timeout(PROVIDER_TIMEOUT)
                .onErrorResume(e -> {
                    System.err.println("Cohere pipeline error: " + e.getMessage());
                    return Mono.just(new ResponseMetrics("Error calling Cohere API.", 0L, 0, 0));
                });

        Mono<ResponseMetrics> openRouterMono = callOpenRouter(prompt)
                .timeout(PROVIDER_TIMEOUT)
                .onErrorResume(e -> {
                    System.err.println("OpenRouter pipeline error: " + e.getMessage());
                    return Mono.just(new ResponseMetrics("Error calling OpenRouter API.", 0L, 0, 0));
                });

        Mono<Tuple3Metrics> combined = Mono.zip(geminiMono, cohereMono, openRouterMono)
                .map(tuple -> new Tuple3Metrics(tuple.getT1(), tuple.getT2(), tuple.getT3()));

        Tuple3Metrics results = combined.block();

        PromptResponse promptResponse = new PromptResponse(prompt, user);

        // Set Gemini response and metrics
        promptResponse.setGeminiResponse(results.gemini.getText());
        promptResponse.setGeminiResponseTime(results.gemini.getResponseTime());
        promptResponse.setGeminiWordCount(results.gemini.getWordCount());
        promptResponse.setGeminiCharCount(results.gemini.getCharCount());

        // Set Cohere response and metrics
        promptResponse.setCohereResponse(results.cohere.getText());
        promptResponse.setCohereResponseTime(results.cohere.getResponseTime());
        promptResponse.setCohereWordCount(results.cohere.getWordCount());
        promptResponse.setCohereCharCount(results.cohere.getCharCount());

        // Set OpenRouter response and metrics
        promptResponse.setOpenRouterResponse(results.openrouter.getText());
        promptResponse.setOpenRouterResponseTime(results.openrouter.getResponseTime());
        promptResponse.setOpenRouterWordCount(results.openrouter.getWordCount());
        promptResponse.setOpenRouterCharCount(results.openrouter.getCharCount());

        PromptResponse saved = repository.save(promptResponse);
        System.out.println("Saved response for user " + user.getEmail() + " with ID: " + saved.getId());
        return saved;
    }

    public List<PromptResponse> getHistoryForUser(User user) {
        return repository.findByUserOrderByCreatedAtDesc(user);
    }

    private Mono<ResponseMetrics> callGemini(String prompt) {
        long startTime = System.currentTimeMillis();
        String requestBody = String.format("{\"contents\":[{\"parts\":[{\"text\":\"%s\"}]}]}", escapeForJson(prompt));

        return webClient.post()
                .uri(geminiApiUrl)
                .header("x-goog-api-key", geminiApiKey)
                .header("Content-Type", "application/json")
                .bodyValue(requestBody)
                .exchangeToMono(resp -> handleResponseWithMapping(resp, GeminiResponse.class,
                        gResp -> extractTextFromGemini(gResp)))
                .map(text -> {
                    long endTime = System.currentTimeMillis();
                    long responseTime = endTime - startTime;
                    int wordCount = text != null ? text.split("\\s+").length : 0;
                    int charCount = text != null ? text.length() : 0;
                    return new ResponseMetrics(text, responseTime, wordCount, charCount);
                })
                .doOnSuccess(metrics -> {
                    if (metrics != null) System.out.println("Gemini Success: " + preview(metrics.getText()) +
                            " (Time: " + metrics.getResponseTime() + "ms, Words: " + metrics.getWordCount() + ")");
                });
    }

    private Mono<ResponseMetrics> callCohere(String prompt) {
        long startTime = System.currentTimeMillis();

        if (prompt == null || prompt.trim().isEmpty()) {
            System.err.println("callCohere aborted: empty prompt");
            return Mono.just(new ResponseMetrics("Empty prompt - no call made to Cohere.", 0L, 0, 0));
        }
        prompt = prompt.trim();

        Map<String, Object> cohereRequest = Map.of(
                "model", "command-a-03-2025",
                "message", prompt,
                "preamble", "You are a helpful assistant that always responds in English.",
                "temperature", 0.75,
                "max_tokens", 300
        );

        try {
            String debugJson = objectMapper.writeValueAsString(cohereRequest);
            System.out.println("Outgoing Cohere JSON: " + debugJson);
        } catch (Exception e) {
            System.err.println("Failed to serialize Cohere request for logging: " + e.getMessage());
        }

        return webClient.post()
                .uri(cohereApiUrl)
                .header("Authorization", "Bearer " + cohereApiKey)
                .header("Content-Type", "application/json")
                .bodyValue(cohereRequest)
                .exchangeToMono(resp -> handleResponseWithMapping(resp, CohereResponse.class,
                        cResp -> extractTextFromCohere(cResp)))
                .map(text -> {
                    long endTime = System.currentTimeMillis();
                    long responseTime = endTime - startTime;
                    int wordCount = text != null ? text.split("\\s+").length : 0;
                    int charCount = text != null ? text.length() : 0;
                    return new ResponseMetrics(text, responseTime, wordCount, charCount);
                })
                .doOnSuccess(metrics -> {
                    if (metrics != null) System.out.println("Cohere Success: " + preview(metrics.getText()) +
                            " (Time: " + metrics.getResponseTime() + "ms, Words: " + metrics.getWordCount() + ")");
                });
    }

    private Mono<ResponseMetrics> callOpenRouter(String prompt) {
        long startTime = System.currentTimeMillis();

        Map<String, Object> body = Map.of(
                "model", "nousresearch/hermes-3-llama-3.1-405b:free", // Changed to faster model
                "messages", new Object[]{Map.of("role", "user", "content", prompt)}
        );

        return webClient.post()
                .uri(openRouterApiUrl)
                .header("Authorization", "Bearer " + openRouterApiKey)
                .header("HTTP-Referer", "http://localhost")
                .header("X-Title", "LLM Explorer")
                .header("Content-Type", "application/json")
                .bodyValue(body)
                .exchangeToMono(resp -> handleResponseWithMapping(resp, OpenRouterResponse.class,
                        oResp -> extractTextFromOpenRouter(oResp)))
                .map(text -> {
                    long endTime = System.currentTimeMillis();
                    long responseTime = endTime - startTime;
                    int wordCount = text != null ? text.split("\\s+").length : 0;
                    int charCount = text != null ? text.length() : 0;
                    return new ResponseMetrics(text, responseTime, wordCount, charCount);
                })
                .doOnSuccess(metrics -> {
                    if (metrics != null) System.out.println("OpenRouter Success: " + preview(metrics.getText()) +
                            " (Time: " + metrics.getResponseTime() + "ms, Words: " + metrics.getWordCount() + ")");
                });
    }



    private <T, R> Mono<R> handleResponseWithMapping(ClientResponse resp, Class<T> dtoClass, java.util.function.Function<T, R> extractor) {
        if (resp.statusCode().is2xxSuccessful()) {
            return resp.bodyToMono(dtoClass)
                    .map(dto -> {
                        try {
                            return extractor.apply(dto);
                        } catch (Exception e) {
                            System.err.println("Mapping/extract error: " + e.getMessage());
                            return (R) ("Malformed provider response.");
                        }
                    });
        } else {
            return resp.bodyToMono(String.class)
                    .defaultIfEmpty("<empty body>")
                    .flatMap(body -> {
                        System.err.println("Provider returned non-2xx. status=" + resp.statusCode() + " body=" + body);
                        return Mono.just((R) ("Error calling provider: " + resp.statusCode() + " - " + body));
                    });
        }
    }

    private String extractTextFromGemini(GeminiResponse resp) {
        if (resp == null || resp.getCandidates() == null || resp.getCandidates().isEmpty())
            return "No response from Gemini.";
        try {
            return resp.getCandidates().get(0).getContent().getParts().get(0).getText();
        } catch (Exception e) {
            System.err.println("Gemini extractor error: " + e.getMessage());
            return "Malformed Gemini response.";
        }
    }

    private String extractTextFromCohere(CohereResponse resp) {
        if (resp == null) return "No response from Cohere.";
        try {
            if (resp.getText() != null && !resp.getText().trim().isEmpty()) {
                return resp.getText();
            }
            if (resp.getGenerations() != null && !resp.getGenerations().isEmpty()) {
                return resp.getGenerations().get(0).getText();
            }
            return "No response text from Cohere.";
        } catch (Exception e) {
            System.err.println("Cohere extractor error: " + e.getMessage());
            return "Malformed Cohere response.";
        }
    }

    private String extractTextFromOpenRouter(OpenRouterResponse resp) {
        if (resp == null || resp.getChoices() == null || resp.getChoices().isEmpty())
            return "No response from OpenRouter.";
        try {
            return resp.getChoices().get(0).getMessage().getContent();
        } catch (Exception e) {
            System.err.println("OpenRouter extractor error: " + e.getMessage());
            return "Malformed OpenRouter response.";
        }
    }

    private static String preview(String s) {
        if (s == null) return "";
        return s.length() <= 60 ? s : s.substring(0, 60) + "...";
    }

    private static String escapeForJson(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "");
    }

    private static class Tuple3Metrics {
        final ResponseMetrics gemini;
        final ResponseMetrics cohere;
        final ResponseMetrics openrouter;

        Tuple3Metrics(ResponseMetrics g, ResponseMetrics c, ResponseMetrics o) {
            this.gemini = g;
            this.cohere = c;
            this.openrouter = o;
        }
    }
}
