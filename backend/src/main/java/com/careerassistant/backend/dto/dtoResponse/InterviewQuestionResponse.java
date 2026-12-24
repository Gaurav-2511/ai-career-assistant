package com.careerassistant.backend.dto.dtoResponse;

import java.util.List;

public record InterviewQuestionResponse(
        String targetRole,
        String experienceLevel,
        String interviewType,
        String difficulty,
        List<InterviewQuestion> questions
) {

    public record InterviewQuestion(
            int questionNumber,
            String category,
            String question,
            String answerGuidance,
            List<String> keyPoints
    ) {
    }
}