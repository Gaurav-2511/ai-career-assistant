package com.careerassistant.backend.service.impl;

import com.careerassistant.backend.dto.dtoRequest.InterviewQuestionRequest;
import com.careerassistant.backend.dto.dtoResponse.InterviewQuestionResponse;
import com.careerassistant.backend.exception.BadRequestException;
import com.careerassistant.backend.service.GeminiService;
import com.careerassistant.backend.service.InterviewQuestionPromptBuilder;
import com.careerassistant.backend.service.InterviewQuestionResponseParser;
import com.careerassistant.backend.service.InterviewQuestionService;
import org.springframework.stereotype.Service;

@Service
public class InterviewQuestionServiceImpl
        implements InterviewQuestionService {

    private final GeminiService geminiService;
    private final InterviewQuestionPromptBuilder promptBuilder;
    private final InterviewQuestionResponseParser responseParser;

    public InterviewQuestionServiceImpl(
            GeminiService geminiService,
            InterviewQuestionPromptBuilder promptBuilder,
            InterviewQuestionResponseParser responseParser
    ) {
        this.geminiService = geminiService;
        this.promptBuilder = promptBuilder;
        this.responseParser = responseParser;
    }

    @Override
    public InterviewQuestionResponse generateQuestions(
            InterviewQuestionRequest request
    ) {

        if (request == null) {
            throw new BadRequestException(
                    "Interview preferences are required."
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

        if (request.interviewType() == null
                || request.interviewType().isBlank()) {
            throw new BadRequestException(
                    "Interview type cannot be empty."
            );
        }

        if (request.difficulty() == null
                || request.difficulty().isBlank()) {
            throw new BadRequestException(
                    "Difficulty level cannot be empty."
            );
        }

        String prompt = promptBuilder.buildPrompt(
                request.targetRole(),
                request.experienceLevel(),
                request.interviewType(),
                request.difficulty()
        );

        String jsonResponse = geminiService.generateContent(prompt);

        return responseParser.parse(jsonResponse);
    }
}