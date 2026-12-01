
package com.aiengg.backend.dto;

public class ResumeUploadResponse {

    private Long id;
    private String fileName;
    private String message;
    private int characterCount;

    public ResumeUploadResponse(
            Long id,
            String fileName,
            String message,
            int characterCount
    ) {
        this.id = id;
        this.fileName = fileName;
        this.message = message;
        this.characterCount = characterCount;
    }

    public Long getId() {
        return id;
    }

    public String getFileName() {
        return fileName;
    }

    public String getMessage() {
        return message;
    }

    public int getCharacterCount() {
        return characterCount;
    }
}
