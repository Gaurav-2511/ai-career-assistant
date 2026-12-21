package com.careerassistant.backend.service.impl;

import com.careerassistant.backend.dto.dtoResponse.ResumeAnalysisResponse;
import com.careerassistant.backend.service.ResumeAnalysisResponseParser;
import org.springframework.stereotype.Component;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@Component
public class ResumeAnalysisResponseParserImpl implements ResumeAnalysisResponseParser {

    private final ObjectMapper objectMapper;

    public ResumeAnalysisResponseParserImpl(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public ResumeAnalysisResponse parse(String jsonResponse) {

        try {
            return objectMapper.readValue(
                    jsonResponse,
                    ResumeAnalysisResponse.class
            );

        } catch (JacksonException exception) {
            throw new IllegalArgumentException(
                    "Failed to parse Gemini JSON response.",
                    exception
            );
        }
    }
}
