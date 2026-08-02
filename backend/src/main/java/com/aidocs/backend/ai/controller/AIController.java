package com.aidocs.backend.ai.controller;


import com.aidocs.backend.ai.dto.ChatRequest;
import com.aidocs.backend.ai.dto.ChatResponse;
import com.aidocs.backend.ai.service.AIService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AIController {

    private final AIService aiService;

    @PostMapping("/chat")
    public ResponseEntity<ChatResponse> chat(@Valid @RequestBody ChatRequest request){
        String answer = aiService.askQuestion(request.getQuestion());

        return ResponseEntity.ok(
                ChatResponse.builder()
                        .answer(answer)
                        .build()
        );

    }
}
