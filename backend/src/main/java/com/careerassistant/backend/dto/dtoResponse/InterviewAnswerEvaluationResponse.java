package com.careerassistant.backend.dto.dtoResponse;

import java.util.List;

public record InterviewAnswerEvaluationResponse(
        int score,
        String scoreLabel,
        List<String> strengths,
        List<String> improvements,
        String improvedAnswer,
        String overallFeedback
) {
}