package com.careerassistant.backend.service.impl;

import com.careerassistant.backend.dto.dtoResponse.InterviewQuestionResponse;
import com.careerassistant.backend.exception.BadRequestException;
import com.careerassistant.backend.service.InterviewQuestionResponseParser;
import org.springframework.stereotype.Component;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@Component
public class InterviewQuestionResponseParserImpl
        implements InterviewQuestionResponseParser {

    private final ObjectMapper objectMapper;

    public InterviewQuestionResponseParserImpl(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public InterviewQuestionResponse parse(String jsonResponse) {

        try {
            InterviewQuestionResponse response =
                    objectMapper.readValue(
                            jsonResponse,
                            InterviewQuestionResponse.class
                    );

            if (response == null
                    || response.questions() == null
                    || response.questions().size() != 10) {

                throw new BadRequestException(
                        "AI generated an invalid interview question response."
                );
            }

            return response;

        } catch (JacksonException exception) {

            throw new BadRequestException(
                    "Unable to process AI interview questions."
            );
        }
    }
}