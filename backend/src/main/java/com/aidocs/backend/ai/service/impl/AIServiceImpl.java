package com.aidocs.backend.ai.service.impl;

import com.aidocs.backend.ai.service.AIService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AIServiceImpl implements AIService {

    private final ChatClient chatClient;

    @Override
    public String askQuestion(String question){
        return chatClient
                .prompt(question)
                .call()
                .content();
    }

}
