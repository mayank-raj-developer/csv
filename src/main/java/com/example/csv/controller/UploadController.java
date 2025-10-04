package com.example.csv.controller;

import com.example.csv.dto.CsvFile;
import com.example.csv.repositories.CsvFileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.stream.Collectors;
@RestController
@RequestMapping("/api/csv")
public class UploadController {
    @Autowired
    private CsvFileRepository csvFileRepository;

    // Upload endpoint
    @PostMapping("/upload")
    public ResponseEntity<String> uploadCsv(@RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("File is empty!");
            }

            // Read CSV raw text
            String rawText;
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
                rawText = reader.lines().collect(Collectors.joining("\n"));
            }

            // Save into MongoDB
            CsvFile csvFile = new CsvFile();
            csvFile.setFileName(file.getOriginalFilename());
            csvFile.setRawText(rawText);
            csvFileRepository.save(csvFile);

            return ResponseEntity.ok("CSV uploaded and stored successfully!");

        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error reading file: " + e.getMessage());
        }
    }
}
