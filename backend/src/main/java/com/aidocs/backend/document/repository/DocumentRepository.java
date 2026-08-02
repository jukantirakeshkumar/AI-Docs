package com.aidocs.backend.document.repository;

import com.aidocs.backend.document.entity.Document;
import com.aidocs.backend.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DocumentRepository extends JpaRepository<Document, Long> {
    List<Document> findByUploadedBy(User user);
}
