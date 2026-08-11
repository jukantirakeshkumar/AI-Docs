package com.aidocs.backend.ai.repository;

import com.aidocs.backend.document.entity.DocumentChunk;
import com.pgvector.PGvector;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class PgVectorSearchRepository {
    private final JdbcTemplate jdbcTemplate;

    public List<DocumentChunk> findSimilarChunks(float[] embedding, int limit){
        PGvector vector = new PGvector(embedding);

        String sql = """
                SELECT id, chunk_index, chunk_text
                FROM document_chunks
                ORDER BY embedding <=> ?
                LIMIT ?
                """;
        return jdbcTemplate.query(
                sql,
                ps -> {
                    ps.setObject(1, vector);
                    ps.setInt(2, limit);
                },
                (ResultSet rs, int rowNum) -> {
                    DocumentChunk chunk = new DocumentChunk();
                    chunk.setId(rs.getLong("id"));
                    chunk.setChunkText(rs.getString("chunk_text"));
                    chunk.setChunkIndex(rs.getInt("chunk_index"));

                    return chunk;
                }
        );
    }
}
