package com.aiengg.backend.service;

import com.aiengg.backend.dto.ResumeMatchResponse;
import com.aiengg.backend.dto.ResumeParseResponse;
import com.aiengg.backend.entity.Resume;
import com.aiengg.backend.repository.ResumeRepository;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ResumeMatchService {

    private final ResumeRepository resumeRepository;
    private final ResumeParserService resumeParserService;

    public ResumeMatchService(
            ResumeRepository resumeRepository,
            ResumeParserService resumeParserService) {

        this.resumeRepository = resumeRepository;
        this.resumeParserService = resumeParserService;
    }

    public ResumeMatchResponse matchResume(
            Long resumeId,
            String jobDescription) {

        Resume resume = resumeRepository.findById(resumeId)
                .orElseThrow(() ->
                        new RuntimeException("Resume not found"));

        // Skills detected in the resume
        ResumeParseResponse parsedResume =
                resumeParserService.parseResume(resumeId);

        List<String> resumeSkills =
                parsedResume.getSkills();

        // Skills detected in the job description
        List<String> requiredSkills =
                resumeParserService.extractSkillsFromText(
                        jobDescription
                );

        if (requiredSkills.isEmpty()) {
            throw new IllegalArgumentException(
                    "No recognized skills found in job description"
            );
        }

        List<String> matchedSkills = new ArrayList<>();
        List<String> missingSkills = new ArrayList<>();

        for (String requiredSkill : requiredSkills) {

            if (resumeSkills.contains(requiredSkill)) {
                matchedSkills.add(requiredSkill);
            } else {
                missingSkills.add(requiredSkill);
            }
        }

        double matchPercentage =
                (matchedSkills.size() * 100.0)
                        / requiredSkills.size();

        matchPercentage = Math.round(matchPercentage * 100.0)
                / 100.0;

        return new ResumeMatchResponse(
                resume.getId(),
                matchPercentage,
                requiredSkills,
                matchedSkills,
                missingSkills
        );
    }
}
