package com.careerassistant.backend.service.impl;

import com.careerassistant.backend.dto.dtoResponse.InterviewAnswerEvaluationResponse;
import com.careerassistant.backend.exception.BadRequestException;
import com.careerassistant.backend.service.InterviewAnswerEvaluationResponseParser;
import org.springframework.stereotype.Component;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@Component
public class InterviewAnswerEvaluationResponseParserImpl
        implements InterviewAnswerEvaluationResponseParser {

    private final ObjectMapper objectMapper;

    public InterviewAnswerEvaluationResponseParserImpl(
            ObjectMapper objectMapper
    ) {
        this.objectMapper = objectMapper;
    }

    @Override
    public InterviewAnswerEvaluationResponse parse(String jsonResponse) {

        try {
            InterviewAnswerEvaluationResponse response =
                    objectMapper.readValue(
                            jsonResponse,
                            InterviewAnswerEvaluationResponse.class
                    );

            if (response == null
                    || response.score() < 0
                    || response.score() > 10
                    || response.scoreLabel() == null
                    || response.strengths() == null
                    || response.improvements() == null
                    || response.improvedAnswer() == null
                    || response.overallFeedback() == null) {

                throw new BadRequestException(
                        "AI generated an invalid interview evaluation response."
                );
            }

            return response;

        } catch (JacksonException exception) {

            throw new BadRequestException(
                    "Unable to process AI interview evaluation."
            );
        }
    }
}