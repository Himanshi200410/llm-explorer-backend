package com.example.llm_explorer.controller;

import com.example.llm_explorer.PromptResponse;
import com.example.llm_explorer.User;
import com.example.llm_explorer.UserRepository;
import com.example.llm_explorer.dto.PromptRequest;
import com.example.llm_explorer.dto.PromptResponseDto;
import com.example.llm_explorer.service.LlmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1")
public class LlmController {
    private final LlmService llmService;
    private final UserRepository userRepository;

    @Autowired
    public LlmController(LlmService llmService, UserRepository userRepository) {
        this.llmService = llmService;
        this.userRepository = userRepository;
    }

    @PostMapping("/prompt")
    public ResponseEntity<PromptResponseDto> handlePrompt(@RequestBody PromptRequest request) {
        User user = getAuthenticatedUser();
        PromptResponse result = llmService.processPrompt(request.getPrompt(), user);
        PromptResponseDto responseDto = convertToDto(result);
        return ResponseEntity.ok(responseDto);
    }

    @GetMapping("/history")
    public ResponseEntity<List<PromptResponseDto>> getHistory() {
        User user = getAuthenticatedUser();
        List<PromptResponse> history = llmService.getHistoryForUser(user);
        List<PromptResponseDto> historyDtos = history.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(historyDtos);
    }

    @PutMapping("/favorite/{id}")
    public ResponseEntity<?> toggleFavorite(@PathVariable Long id) {
        try {
            User user = getAuthenticatedUser();

            PromptResponse response = llmService.repository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Response not found"));

            if (!response.getUser().getId().equals(user.getId())) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body("You don't have permission to modify this response");
            }

            response.setIsFavorite(!response.getIsFavorite());
            llmService.repository.save(response);

            return ResponseEntity.ok(Map.of("isFavorite", response.getIsFavorite()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error toggling favorite: " + e.getMessage());
        }
    }

    @GetMapping("/favorites")
    public ResponseEntity<List<PromptResponseDto>> getFavorites() {
        try {
            User user = getAuthenticatedUser();
            List<PromptResponse> favorites = llmService.repository
                    .findByUserAndIsFavoriteTrueOrderByCreatedAtDesc(user);

            List<PromptResponseDto> favoriteDtos = favorites.stream()
                    .map(this::convertToDto)
                    .collect(Collectors.toList());

            return ResponseEntity.ok(favoriteDtos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    private User getAuthenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentPrincipalName = authentication.getName();
        return userRepository.findByEmail(currentPrincipalName)
                .orElseThrow(() -> new RuntimeException("Authenticated user not found in database"));
    }

    private PromptResponseDto convertToDto(PromptResponse entity) {
        PromptResponseDto dto = new PromptResponseDto();
        dto.setId(entity.getId());
        dto.setPrompt(entity.getPrompt());
        dto.setGeminiResponse(entity.getGeminiResponse());
        dto.setCohereResponse(entity.getCohereResponse());
        dto.setOpenRouterResponse(entity.getOpenRouterResponse());
        dto.setCreatedAt(entity.getCreatedAt());

        // Add metrics
        dto.setGeminiResponseTime(entity.getGeminiResponseTime());
        dto.setGeminiWordCount(entity.getGeminiWordCount());
        dto.setGeminiCharCount(entity.getGeminiCharCount());

        dto.setCohereResponseTime(entity.getCohereResponseTime());
        dto.setCohereWordCount(entity.getCohereWordCount());
        dto.setCohereCharCount(entity.getCohereCharCount());

        dto.setOpenRouterResponseTime(entity.getOpenRouterResponseTime());
        dto.setOpenRouterWordCount(entity.getOpenRouterWordCount());
        dto.setOpenRouterCharCount(entity.getOpenRouterCharCount());

        dto.setIsFavorite(entity.getIsFavorite());

        return dto;
    }
}