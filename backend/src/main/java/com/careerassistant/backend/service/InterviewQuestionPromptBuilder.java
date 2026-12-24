package com.careerassistant.backend.service;

public interface InterviewQuestionPromptBuilder {

    String buildPrompt(
            String targetRole,
            String experienceLevel,
            String interviewType,
            String difficulty
    );
}