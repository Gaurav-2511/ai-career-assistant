package com.careerassistant.backend.service;

import com.careerassistant.backend.dto.dtoResponse.InterviewQuestionResponse;

public interface InterviewQuestionResponseParser {

    InterviewQuestionResponse parse(String jsonResponse);
}