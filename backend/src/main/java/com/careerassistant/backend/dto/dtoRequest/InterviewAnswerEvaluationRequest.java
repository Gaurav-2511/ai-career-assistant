package com.careerassistant.backend.dto.dtoRequest;

public record InterviewAnswerEvaluationRequest(
        String targetRole,
        String experienceLevel,
        String difficulty,
        String question,
        String candidateAnswer
) {
}