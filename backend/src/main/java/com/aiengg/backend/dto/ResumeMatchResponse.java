package com.aiengg.backend.dto;

import java.util.List;

public class ResumeMatchResponse {

    private Long resumeId;
    private double matchPercentage;
    private List<String> requiredSkills;
    private List<String> matchedSkills;
    private List<String> missingSkills;

    public ResumeMatchResponse(
            Long resumeId,
            double matchPercentage,
            List<String> requiredSkills,
            List<String> matchedSkills,
            List<String> missingSkills) {

        this.resumeId = resumeId;
        this.matchPercentage = matchPercentage;
        this.requiredSkills = requiredSkills;
        this.matchedSkills = matchedSkills;
        this.missingSkills = missingSkills;
    }

    public Long getResumeId() {
        return resumeId;
    }

    public double getMatchPercentage() {
        return matchPercentage;
    }

    public List<String> getRequiredSkills() {
        return requiredSkills;
    }

    public List<String> getMatchedSkills() {
        return matchedSkills;
    }

    public List<String> getMissingSkills() {
        return missingSkills;
    }
}
