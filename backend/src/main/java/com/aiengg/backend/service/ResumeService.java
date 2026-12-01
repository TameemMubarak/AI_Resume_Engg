
package com.aiengg.backend.service;

import com.aiengg.backend.entity.Resume;
import com.aiengg.backend.repository.ResumeRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class ResumeService {

    private final ResumeRepository resumeRepository;
    private final PdfExtractionService pdfExtractionService;

    public ResumeService(
            ResumeRepository resumeRepository,
            PdfExtractionService pdfExtractionService
    ) {
        this.resumeRepository = resumeRepository;
        this.pdfExtractionService = pdfExtractionService;
    }

    public Resume uploadResume(MultipartFile file) throws IOException {

        if (file.isEmpty()) {
            throw new IllegalArgumentException("Please upload a PDF file");
        }

        String originalFileName = file.getOriginalFilename();

        if (originalFileName == null ||
                !originalFileName.toLowerCase().endsWith(".pdf")) {
            throw new IllegalArgumentException("Only PDF files are allowed");
        }

        if (file.getSize() > 5 * 1024 * 1024) {
            throw new IllegalArgumentException("PDF must be smaller than 5 MB");
        }

        String storedFileName = UUID.randomUUID() + ".pdf";

        Path uploadDirectory = Paths.get("uploads", "resumes")
                .toAbsolutePath()
                .normalize();

        Files.createDirectories(uploadDirectory);

        Path filePath = uploadDirectory.resolve(storedFileName);

        file.transferTo(filePath);

        try {
            String extractedText =
                    pdfExtractionService.extractText(filePath.toFile());

            if (extractedText == null || extractedText.isBlank()) {
                throw new IllegalArgumentException(
                        "No readable text found in PDF. Please upload a text-based resume."
                );
            }

            Resume resume = new Resume(
                    originalFileName,
                    "application/pdf",
                    filePath.toString(),
                    extractedText
            );

            return resumeRepository.save(resume);

        } catch (IOException | RuntimeException exception) {
            Files.deleteIfExists(filePath);
            throw exception;
        }
    }
}
