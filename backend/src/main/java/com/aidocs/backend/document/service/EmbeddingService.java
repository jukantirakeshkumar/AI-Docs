package com.aidocs.backend.document.service;

public interface EmbeddingService {
    float[] generateEmbedding(String text);
}
