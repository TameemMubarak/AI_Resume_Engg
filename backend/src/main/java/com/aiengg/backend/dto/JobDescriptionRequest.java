package com.aiengg.backend.dto;

import jakarta.validation.constraints.NotBlank;

public class JobDescriptionRequest {

    @NotBlank(message = "Job description cannot be empty")
    private String jobDescription;

    public String getJobDescription() {
        return jobDescription;
    }

    public void setJobDescription(String jobDescription) {
        this.jobDescription = jobDescription;
    }
}
