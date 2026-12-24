package com.careerassistant.backend.service;

import com.careerassistant.backend.dto.dtoRequest.InterviewQuestionRequest;
import com.careerassistant.backend.dto.dtoResponse.InterviewQuestionResponse;

public interface InterviewQuestionService {

    InterviewQuestionResponse generateQuestions(
            InterviewQuestionRequest request
    );
}