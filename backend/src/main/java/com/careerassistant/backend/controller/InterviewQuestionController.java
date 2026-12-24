package com.careerassistant.backend.controller;

import com.careerassistant.backend.dto.dtoRequest.InterviewQuestionRequest;
import com.careerassistant.backend.dto.dtoResponse.ApiResponse;
import com.careerassistant.backend.dto.dtoResponse.InterviewQuestionResponse;
import com.careerassistant.backend.service.InterviewQuestionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/interview-prep")
public class InterviewQuestionController {

    private final InterviewQuestionService interviewQuestionService;

    public InterviewQuestionController(
            InterviewQuestionService interviewQuestionService
    ) {
        this.interviewQuestionService = interviewQuestionService;
    }

    @PostMapping("/questions")
    public ResponseEntity<?> generateQuestions(
            @RequestBody InterviewQuestionRequest request
    ) {

        InterviewQuestionResponse response =
                interviewQuestionService.generateQuestions(request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Interview questions generated successfully.",
                        response
                )
        );
    }
}