package com.aidocs.backend.ai.service.impl;

import com.aidocs.backend.ai.repository.PgVectorSearchRepository;
import com.aidocs.backend.ai.service.EmbeddingService;
import com.aidocs.backend.ai.service.RagService;
import com.aidocs.backend.document.entity.DocumentChunk;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class RagServiceImpl implements RagService {

    private final EmbeddingService embeddingService;
    private final PgVectorSearchRepository vectorSearchRepository;
    private final ChatClient chatClient;
    @Override
    public String askQuestion(String question) {

        float[] questionEmbedding = embeddingService.generateEmbedding(question);

        List<DocumentChunk> chunks = vectorSearchRepository.findSimilarChunks(questionEmbedding,5);

        StringBuilder context = new StringBuilder();

        for(DocumentChunk chunk: chunks){
            context.append(chunk.getChunkText()).append("\n\n");
        }

        String prompt = """
                You are an AI assistant that answers questions
                using only the provided document context.

                If the answer is not present in the context,
                say:
                "I could not find this information in the document."

                Context:

                %s


                Question:

                %s
                """.formatted(
                context,
                question
        );

        return chatClient
                .prompt()
                .user(prompt)
                .call()
                .content();
    }
}
