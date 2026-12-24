package com.careerassistant.backend.service.impl;

import com.careerassistant.backend.dto.dtoResponse.SkillGapAnalysisResponse;
import com.careerassistant.backend.service.GeminiService;
import com.careerassistant.backend.service.SkillGapAnalysisPromptBuilder;
import com.careerassistant.backend.service.SkillGapAnalysisResponseParser;
import com.careerassistant.backend.service.SkillGapAnalysisService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SkillGapAnalysisServiceImpl implements SkillGapAnalysisService {

    private final GeminiService geminiService;
    private final SkillGapAnalysisPromptBuilder promptBuilder;
    private final SkillGapAnalysisResponseParser responseParser;

    public SkillGapAnalysisServiceImpl(
            GeminiService geminiService,
            SkillGapAnalysisPromptBuilder promptBuilder,
            SkillGapAnalysisResponseParser responseParser
    ) {
        this.geminiService = geminiService;
        this.promptBuilder = promptBuilder;
        this.responseParser = responseParser;
    }

    @Override
    public SkillGapAnalysisResponse analyzeSkillGap(
            String targetRole,
            List<String> currentSkills,
            String experienceLevel
    ) {

        if (targetRole == null || targetRole.isBlank()) {
            throw new IllegalArgumentException("Target job role is required.");
        }

        if (currentSkills == null || currentSkills.isEmpty()) {
            throw new IllegalArgumentException("Current skills are required.");
        }

        if (experienceLevel == null || experienceLevel.isBlank()) {
            throw new IllegalArgumentException("Experience level is required.");
        }

        String prompt = promptBuilder.buildPrompt(
                targetRole.trim(),
                currentSkills,
                experienceLevel.trim()
        );

        String geminiResponse = geminiService.generateContent(prompt);

        return responseParser.parse(geminiResponse);
    }
}
