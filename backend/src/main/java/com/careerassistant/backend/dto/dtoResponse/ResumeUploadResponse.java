package com.careerassistant.backend.dto.dtoResponse;

public class ResumeUploadResponse {

    private String fileName;
    private String contentType;
    private long fileSize;
    private String extractedText;

    public ResumeUploadResponse(
            String fileName,
            String contentType,
            long fileSize,
            String extractedText
    ) {
        this.fileName = fileName;
        this.contentType = contentType;
        this.fileSize = fileSize;
        this.extractedText = extractedText;
    }

    public String getFileName() {
        return fileName;
    }

    public String getContentType() {
        return contentType;
    }

    public long getFileSize() {
        return fileSize;
    }

    public String getExtractedText() {
        return extractedText;
    }
}
