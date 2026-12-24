package com.careerassistant.backend.service;

public interface InterviewAnswerEvaluationPromptBuilder {

    String buildPrompt(
            String targetRole,
            String experienceLevel,
            String difficulty,
            String question,
            String candidateAnswer
    );
}