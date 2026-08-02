package com.aidocs.backend.document.controller;


import com.aidocs.backend.document.dto.UploadResponse;
import com.aidocs.backend.document.service.DocumentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/documents")
@RequiredArgsConstructor
public class DocumentController {

    private final DocumentService documentService;

    @PostMapping("/upload")
    public ResponseEntity<UploadResponse> uploadDocument(@RequestParam("file")MultipartFile file, Authentication authentication) throws IOException{
        String email = authentication.getName();
        UploadResponse response=documentService.uploadDocument(file,email);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
