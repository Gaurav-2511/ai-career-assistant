package com.careerassistant.backend.dto.dtoRequest;

public record InterviewQuestionRequest(
        String targetRole,
        String experienceLevel,
        String interviewType,
        String difficulty
) {
}