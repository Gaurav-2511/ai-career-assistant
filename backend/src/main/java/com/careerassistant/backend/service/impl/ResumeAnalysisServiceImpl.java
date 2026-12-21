package com.careerassistant.backend.service.impl;

import com.careerassistant.backend.dto.dtoResponse.ResumeAnalysisResponse;
import com.careerassistant.backend.service.GeminiService;
import com.careerassistant.backend.service.ResumeAnalysisPromptBuilder;
import com.careerassistant.backend.service.ResumeAnalysisResponseParser;
import com.careerassistant.backend.service.ResumeAnalysisService;
import org.springframework.stereotype.Service;

@Service
public class ResumeAnalysisServiceImpl implements ResumeAnalysisService {

    private final GeminiService geminiService;
    private final ResumeAnalysisPromptBuilder promptBuilder;
    private final ResumeAnalysisResponseParser responseParser;

    public ResumeAnalysisServiceImpl(
            GeminiService geminiService,
            ResumeAnalysisPromptBuilder promptBuilder,
            ResumeAnalysisResponseParser responseParser
    ) {
        this.geminiService = geminiService;
        this.promptBuilder = promptBuilder;
        this.responseParser = responseParser;
    }

    @Override
    public ResumeAnalysisResponse analyzeResume(String resumeText) {

        if (resumeText == null || resumeText.isBlank()) {
            throw new IllegalArgumentException(
                    "Resume text cannot be empty."
            );
        }

        // 1. Build AI prompt
        String prompt = promptBuilder.buildPrompt(resumeText);

        // 2. Generate structured JSON using Gemini
        String jsonResponse = geminiService.generateContent(prompt);

        // 3. Parse JSON into Java DTO
        return responseParser.parse(jsonResponse);
    }
}
