package com.example.llm_explorer;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PromptResponseRepository extends JpaRepository<PromptResponse, Long> {
    List<PromptResponse> findByUserOrderByCreatedAtDesc(User user);
    List<PromptResponse> findByUserAndIsFavoriteTrueOrderByCreatedAtDesc(User user);
}