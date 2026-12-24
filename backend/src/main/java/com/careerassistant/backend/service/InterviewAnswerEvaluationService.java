package com.careerassistant.backend.service;

import com.careerassistant.backend.dto.dtoRequest.InterviewAnswerEvaluationRequest;
import com.careerassistant.backend.dto.dtoResponse.InterviewAnswerEvaluationResponse;

public interface InterviewAnswerEvaluationService {

    InterviewAnswerEvaluationResponse evaluateAnswer(
            InterviewAnswerEvaluationRequest request
    );
}