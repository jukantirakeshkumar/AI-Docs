package com.aidocs.backend.document.service;

import lombok.extern.slf4j.Slf4j;
import org.apache.tika.Tika;
import org.springframework.stereotype.Service;

import java.io.File;

@Service
@Slf4j
public class TextExtractionService {
    private final Tika tika = new Tika();

    public String extract(File file){
        try{
            return tika.parseToString(file);
        } catch (Exception e){
            throw new RuntimeException("Unable to extract text", e);
        }
    }
}
