package com.careerassistant.backend.service.impl;

import com.careerassistant.backend.dto.dtoResponse.JobMatchAnalysisResponse;
import com.careerassistant.backend.service.JobMatchResponseParser;
import org.springframework.stereotype.Component;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@Component
public class JobMatchResponseParserImpl implements JobMatchResponseParser {

    private final ObjectMapper objectMapper;

    public JobMatchResponseParserImpl(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public JobMatchAnalysisResponse parse(String jsonResponse) {
        try {
            return objectMapper.readValue(
                    jsonResponse,
                    JobMatchAnalysisResponse.class
            );
        } catch (JacksonException exception) {
            throw new IllegalArgumentException(
                    "Failed to parse Gemini job match analysis JSON response.",
                    exception
            );
        }
    }
}
