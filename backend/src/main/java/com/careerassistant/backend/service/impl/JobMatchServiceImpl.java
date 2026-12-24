package com.careerassistant.backend.service.impl;

import com.careerassistant.backend.dto.dtoResponse.JobMatchAnalysisResponse;
import com.careerassistant.backend.exception.BadRequestException;
import com.careerassistant.backend.service.GeminiService;
import com.careerassistant.backend.service.JobMatchPromptBuilder;
import com.careerassistant.backend.service.JobMatchResponseParser;
import com.careerassistant.backend.service.JobMatchService;

import org.springframework.stereotype.Service;

@Service
public class JobMatchServiceImpl implements JobMatchService {

    private final GeminiService geminiService;
    private final JobMatchPromptBuilder jobMatchPromptBuilder;
    private final JobMatchResponseParser jobMatchResponseParser;

    public JobMatchServiceImpl(
            GeminiService geminiService,
            JobMatchPromptBuilder jobMatchPromptBuilder,
            JobMatchResponseParser jobMatchResponseParser
    ) {
        this.geminiService = geminiService;
        this.jobMatchPromptBuilder = jobMatchPromptBuilder;
        this.jobMatchResponseParser = jobMatchResponseParser;
    }

    @Override
    public JobMatchAnalysisResponse analyzeJobMatch(
            String resumeText,
            String jobDescription
    ) {

        // 1. Validate resume text
        if (resumeText == null || resumeText.isBlank()) {
            throw new BadRequestException(
                    "Resume text cannot be empty."
            );
        }

        // 2. Validate job description
        if (jobDescription == null || jobDescription.isBlank()) {
            throw new BadRequestException(
                    "Job description cannot be empty."
            );
        }

        // 3. Build Gemini prompt
        String prompt = jobMatchPromptBuilder.buildPrompt(
                resumeText,
                jobDescription
        );

        // 4. Generate AI response
        String jsonResponse = geminiService.generateContent(prompt);

        // 5. Parse JSON response
        return jobMatchResponseParser.parse(jsonResponse);
    }
}
