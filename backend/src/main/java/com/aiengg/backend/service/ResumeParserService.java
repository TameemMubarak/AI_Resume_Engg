package com.aiengg.backend.service;

import com.aiengg.backend.dto.ResumeParseResponse;
import com.aiengg.backend.entity.Resume;
import com.aiengg.backend.repository.ResumeRepository;

import org.springframework.stereotype.Service;

import com.aiengg.backend.util.SkillMatcher;

import java.util.*;
import java.util.regex.Pattern;

@Service
public class ResumeParserService {

    private final ResumeRepository resumeRepository;

    public ResumeParserService(ResumeRepository resumeRepository) {
        this.resumeRepository = resumeRepository;
    }

  //  private static final List<String> SKILL_KEYWORDS = List.of(
    //        "Java",
      //      "Python",
        //    "JavaScript",
          //  "TypeScript",
         //   "React",
         //  "Spring Boot",
       //     "Spring",
       //     "MySQL",
        //    "SQL",
         //   "MongoDB",
          //  "Node.js",
         //   "HTML",
         //   "CSS",
         //   "Bootstrap",
          //  "REST API",
         //   "Git",
         //   "GitHub",
         //   "Docker",
         //   "AWS"
    //);

    private static final Map<String, List<String>> SECTION_HEADINGS =
            Map.of(
                    "education", List.of(
                            "education",
                            "academic background",
                            "educational qualification"
                    ),
                    "experience", List.of(
                            "experience",
                            "work experience",
                            "professional experience",
                            "internship",
                            "internships"
                    ),
                    "projects", List.of(
                            "projects",
                            "personal projects",
                            "academic projects",
                            "project experience"
                    ),
                    "achievements", List.of(
                            "achievements",
                            "certifications",
                            "certificates",
                            "awards"
                    )
            );

    public ResumeParseResponse parseResume(Long resumeId) {

        Resume resume = resumeRepository.findById(resumeId)
                .orElseThrow(() ->
                        new RuntimeException("Resume not found"));

        String resumeText = resume.getExtractedText();

        List<String> skills = extractSkillsFromText(resumeText);

        Map<String, String> sections =
                extractSections(resumeText);

        return new ResumeParseResponse(
                resume.getId(),
                resume.getFileName(),
                skills,
                sections
        );
    }

public List<String> extractSkillsFromText(String text) {
    return SkillMatcher.extractSkills(text);
}

    private Map<String, String> extractSections(String text) {

        Map<String, StringBuilder> extracted =
                new LinkedHashMap<>();

        for (String section : SECTION_HEADINGS.keySet()) {
            extracted.put(section, new StringBuilder());
        }

        String currentSection = null;

        String[] lines = text.split("\\R");

        for (String line : lines) {

            String normalizedLine = line
                    .trim()
                    .toLowerCase()
                    .replaceAll("[^a-z ]", "")
                    .trim();

            String detectedSection = findSection(normalizedLine);

            if (detectedSection != null) {
                currentSection = detectedSection;
                continue;
            }

            if (currentSection != null) {
                extracted.get(currentSection)
                        .append(line)
                        .append("\n");
            }
        }

        Map<String, String> result = new LinkedHashMap<>();

        for (Map.Entry<String, StringBuilder> entry
                : extracted.entrySet()) {

            String content = entry.getValue().toString().trim();

            if (!content.isEmpty()) {
                result.put(entry.getKey(), content);
            }
        }

        return result;
    }

    private String findSection(String heading) {

        for (Map.Entry<String, List<String>> entry
                : SECTION_HEADINGS.entrySet()) {

            if (entry.getValue().contains(heading)) {
                return entry.getKey();
            }
        }

        return null;
    }
}
