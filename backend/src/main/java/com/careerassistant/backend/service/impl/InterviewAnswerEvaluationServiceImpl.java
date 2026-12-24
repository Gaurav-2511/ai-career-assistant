package com.careerassistant.backend.service.impl;

import com.careerassistant.backend.dto.dtoRequest.InterviewAnswerEvaluationRequest;
import com.careerassistant.backend.dto.dtoResponse.InterviewAnswerEvaluationResponse;
import com.careerassistant.backend.exception.BadRequestException;
import com.careerassistant.backend.service.GeminiService;
import com.careerassistant.backend.service.InterviewAnswerEvaluationPromptBuilder;
import com.careerassistant.backend.service.InterviewAnswerEvaluationResponseParser;
import com.careerassistant.backend.service.InterviewAnswerEvaluationService;
import org.springframework.stereotype.Service;

@Service
public class InterviewAnswerEvaluationServiceImpl
        implements InterviewAnswerEvaluationService {

    private final GeminiService geminiService;
    private final InterviewAnswerEvaluationPromptBuilder promptBuilder;
    private final InterviewAnswerEvaluationResponseParser responseParser;

    public InterviewAnswerEvaluationServiceImpl(
            GeminiService geminiService,
            InterviewAnswerEvaluationPromptBuilder promptBuilder,
            InterviewAnswerEvaluationResponseParser responseParser
    ) {
        this.geminiService = geminiService;
        this.promptBuilder = promptBuilder;
        this.responseParser = responseParser;
    }

    @Override
    public InterviewAnswerEvaluationResponse evaluateAnswer(
            InterviewAnswerEvaluationRequest request
    ) {

        if (request == null) {
            throw new BadRequestException(
                    "Interview answer details are required."
            );
        }

        if (request.targetRole() == null || request.targetRole().isBlank()) {
            throw new BadRequestException(
                    "Target job role cannot be empty."
            );
        }

        if (request.experienceLevel() == null
                || request.experienceLevel().isBlank()) {
            throw new BadRequestException(
                    "Experience level cannot be empty."
            );
        }

        if (request.difficulty() == null || request.difficulty().isBlank()) {
            throw new BadRequestException(
                    "Difficulty level cannot be empty."
            );
        }

        if (request.question() == null || request.question().isBlank()) {
            throw new BadRequestException(
                    "Interview question cannot be empty."
            );
        }

        if (request.candidateAnswer() == null
                || request.candidateAnswer().isBlank()) {
            throw new BadRequestException(
                    "Candidate answer cannot be empty."
            );
        }

        String prompt = promptBuilder.buildPrompt(
                request.targetRole(),
                request.experienceLevel(),
                request.difficulty(),
                request.question(),
                request.candidateAnswer()
        );

        String jsonResponse = geminiService.generateContent(prompt);

        return responseParser.parse(jsonResponse);
    }
}