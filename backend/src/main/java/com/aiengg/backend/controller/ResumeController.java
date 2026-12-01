
package com.aiengg.backend.controller;

import com.aiengg.backend.dto.ResumeUploadResponse;
import com.aiengg.backend.entity.Resume;
import com.aiengg.backend.service.ResumeService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.aiengg.backend.service.ResumeParserService;
import com.aiengg.backend.dto.ResumeParseResponse;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.ResponseEntity;

import com.aiengg.backend.dto.JobDescriptionRequest;
import com.aiengg.backend.dto.ResumeMatchResponse;
import com.aiengg.backend.service.ResumeMatchService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;

import java.io.IOException;

@RestController
@RequestMapping("/api/resumes")
public class ResumeController {

    private final ResumeService resumeService;

private final ResumeParserService resumeParserService;

private final ResumeMatchService resumeMatchService;
    
    public ResumeController(
        ResumeService resumeService,
        ResumeParserService resumeParserService,
        ResumeMatchService resumeMatchService) {
    this.resumeMatchService = resumeMatchService;
    this.resumeService = resumeService;
    this.resumeParserService = resumeParserService;
}



@PostMapping("/{id}/match")
public ResponseEntity<ResumeMatchResponse> matchResume(
        @PathVariable Long id,
        @Valid @RequestBody JobDescriptionRequest request) {

    ResumeMatchResponse response =
            resumeMatchService.matchResume(
                    id,
                    request.getJobDescription()
            );

    return ResponseEntity.ok(response);
}


@GetMapping("/{id}/parse")
public ResponseEntity<ResumeParseResponse> parseResume(
        @PathVariable Long id) {

    ResumeParseResponse response =
            resumeParserService.parseResume(id);

    return ResponseEntity.ok(response);
}

    @PostMapping("/upload")
    public ResponseEntity<ResumeUploadResponse> uploadResume(
            @RequestParam("file") MultipartFile file
    ) throws IOException {

        Resume resume = resumeService.uploadResume(file);

        ResumeUploadResponse response = new ResumeUploadResponse(
                resume.getId(),
                resume.getFileName(),
                "Resume uploaded and parsed successfully",
                resume.getExtractedText().length()
        );

        return ResponseEntity.ok(response);
    }
}

