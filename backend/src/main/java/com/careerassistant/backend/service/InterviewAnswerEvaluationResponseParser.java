package com.careerassistant.backend.service;

import com.careerassistant.backend.dto.dtoResponse.InterviewAnswerEvaluationResponse;

public interface InterviewAnswerEvaluationResponseParser {

    InterviewAnswerEvaluationResponse parse(String jsonResponse);
}