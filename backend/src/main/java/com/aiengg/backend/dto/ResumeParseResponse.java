package com.aiengg.backend.dto;

import java.util.List;
import java.util.Map;

public class ResumeParseResponse {

    private Long resumeId;
    private String fileName;
    private List<String> skills;
    private Map<String, String> sections;

    public ResumeParseResponse(
            Long resumeId,
            String fileName,
            List<String> skills,
            Map<String, String> sections) {

        this.resumeId = resumeId;
        this.fileName = fileName;
        this.skills = skills;
        this.sections = sections;
    }

    public Long getResumeId() {
        return resumeId;
    }

    public String getFileName() {
        return fileName;
    }

    public List<String> getSkills() {
        return skills;
    }

    public Map<String, String> getSections() {
        return sections;
    }
}
