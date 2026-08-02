package com.aidocs.backend.document.repository;

import com.pgvector.PGvector;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class PgVectorRepository {

    private final JdbcTemplate jdbcTemplate;

    public void updateEmbedding(Long chunkId, float[] embedding) {

        PGvector vector = new PGvector(embedding);

        jdbcTemplate.update(
                "UPDATE document_chunks SET embedding = ? WHERE id = ?",
                ps -> {
                    ps.setObject(1, vector);
                    ps.setLong(2, chunkId);
                }
        );
    }
}