package com.aidocs.backend.document.service;

import com.aidocs.backend.document.entity.Document;
import com.aidocs.backend.document.entity.DocumentChunk;
import com.aidocs.backend.document.repository.DocumentChunkRepository;
import com.aidocs.backend.document.repository.PgVectorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DocumentProcessingService {

    private final TextExtractionService extractionService;
    private final TextChunkingService chunkingService;
    private final DocumentChunkRepository chunkRepository;
    private final EmbeddingService embeddingService;
    private final PgVectorRepository pgVectorRepository;

    public void process(Document document) {

        File file = new File(document.getFilePath());

        String text = extractionService.extract(file);

        List<String> chunks = chunkingService.chunk(text);

        int index = 0;

        for (String chunkText : chunks) {

            DocumentChunk chunk = DocumentChunk.builder()
                    .document(document)
                    .chunkIndex(index++)
                    .chunkText(chunkText)
                    .build();

            // Save first to generate ID
            chunk = chunkRepository.save(chunk);

            // Generate embedding
            float[] embedding = embeddingService.generateEmbedding(chunkText);

            // Store embedding in pgvector column
            pgVectorRepository.updateEmbedding(chunk.getId(), embedding);
        }
    }
}