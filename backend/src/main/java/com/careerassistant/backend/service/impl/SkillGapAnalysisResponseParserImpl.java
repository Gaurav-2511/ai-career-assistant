package com.careerassistant.backend.service.impl;

import com.careerassistant.backend.dto.dtoResponse.SkillGapAnalysisResponse;
import com.careerassistant.backend.service.SkillGapAnalysisResponseParser;
import org.springframework.stereotype.Service;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@Service
public class SkillGapAnalysisResponseParserImpl implements SkillGapAnalysisResponseParser {

    private final ObjectMapper objectMapper;

    public SkillGapAnalysisResponseParserImpl(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public SkillGapAnalysisResponse parse(String jsonResponse) {

        try {
            return objectMapper.readValue(
                    jsonResponse,
                    SkillGapAnalysisResponse.class
            );

        } catch (JacksonException exception) {
            throw new IllegalArgumentException(
                    "Failed to parse Gemini skill gap analysis JSON response.",
                    exception
            );
        }
    }
}