package com.aidocs.backend.document.service;

import com.aidocs.backend.document.dto.UploadResponse;
import com.aidocs.backend.document.entity.Document;
import com.aidocs.backend.document.repository.DocumentRepository;
import com.aidocs.backend.user.entity.User;
import com.aidocs.backend.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DocumentService {
    private final DocumentRepository documentRepository;
    private final UserRepository userRepository;
    private final DocumentProcessingService documentProcessingService;

    @Value("${file.upload-dir}")
    private String uploadDir;

    public UploadResponse uploadDocument(MultipartFile file, String email) throws IOException{
        if(file.isEmpty()){
            throw new RuntimeException("Please upload a file");
        }

        if(!"application/pdf".equals(file.getContentType())){
            throw new RuntimeException("Only PDF files are allowed.");
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(()-> new UsernameNotFoundException("User not found"));

        Path uploadPath = Paths.get(uploadDir);

        if(!Files.exists(uploadPath)){
            Files.createDirectories(uploadPath);
        }

        String uniqueFileName = UUID.randomUUID()+"_"+ file.getOriginalFilename();

        Path filePath = uploadPath.resolve(uniqueFileName);

        Files.copy(
                file.getInputStream(),
                filePath,
                StandardCopyOption.REPLACE_EXISTING
        );

        Document document = Document.builder()
                .fileName(file.getOriginalFilename())
                .contentType(file.getContentType())
                .fileSize(file.getSize())
                .filePath(filePath.toString())
                .uploadedAt(LocalDateTime.now())
                .uploadedBy(user)
                .build();

        Document savedDocument = documentRepository.save(document);

        documentProcessingService.process(savedDocument);

        return UploadResponse.builder()
                .documentId(document.getId())
                .fileName(document.getFileName())
                .message("Document uploaded successfully.")
                .build();

    }
}
