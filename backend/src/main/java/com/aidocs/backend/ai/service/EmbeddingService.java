package com.aidocs.backend.ai.service;

import com.aidocs.backend.document.entity.Document;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmbeddingService {
    private final EmbeddingModel embeddingModel;

    public float[] generateEmbedding(String text){
        log.info("Generating embedding for text chunk...");

        return embeddingModel.embed(text);
    }

    public List<float[]> generateEmbeddings(List<String> chunks){

        log.info("Generating embeddings for {} chunks", chunks.size());

        return embeddingModel.embed(chunks);
    }

}
