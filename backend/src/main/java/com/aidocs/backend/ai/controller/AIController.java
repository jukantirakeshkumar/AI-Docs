package com.aidocs.backend.ai.controller;


import com.aidocs.backend.ai.dto.ChatRequest;
import com.aidocs.backend.ai.dto.ChatResponse;
import com.aidocs.backend.ai.repository.PgVectorSearchRepository;
import com.aidocs.backend.ai.service.AIService;
import com.aidocs.backend.ai.service.RagService;
import com.aidocs.backend.document.entity.DocumentChunk;
import com.aidocs.backend.document.service.EmbeddingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AIController {

    private final AIService aiService;
    private final EmbeddingService embeddingService;
    private final PgVectorSearchRepository searchRepository;
    private final RagService ragService;

    @PostMapping("/chat")
    public ResponseEntity<ChatResponse> chat(@Valid @RequestBody ChatRequest request){
        String answer = aiService.askQuestion(request.getQuestion());

        return ResponseEntity.ok(
                ChatResponse.builder()
                        .answer(answer)
                        .build()
        );

    }

    @GetMapping("/ask")
    public String ask(@RequestParam String question){
        return ragService.askQuestion(question);
    }
    @GetMapping("/test-search")
    public List<DocumentChunk> testSearch(@RequestParam String question) {

        float[] embedding = embeddingService.generateEmbedding(question);

        return searchRepository.findSimilarChunks(embedding, 5);
    }
}
