package com.careerassistant.backend.controller;

import com.careerassistant.backend.dto.dtoRequest.InterviewAnswerEvaluationRequest;
import com.careerassistant.backend.dto.dtoResponse.ApiResponse;
import com.careerassistant.backend.dto.dtoResponse.InterviewAnswerEvaluationResponse;
import com.careerassistant.backend.service.InterviewAnswerEvaluationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/interview-prep")
public class InterviewAnswerEvaluationController {

    private final InterviewAnswerEvaluationService evaluationService;

    public InterviewAnswerEvaluationController(
            InterviewAnswerEvaluationService evaluationService
    ) {
        this.evaluationService = evaluationService;
    }

    @PostMapping("/evaluate")
    public ResponseEntity<ApiResponse<InterviewAnswerEvaluationResponse>>
    evaluateAnswer(
            @RequestBody InterviewAnswerEvaluationRequest request
    ) {

        InterviewAnswerEvaluationResponse response =
                evaluationService.evaluateAnswer(request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Interview answer evaluated successfully.",
                        response
                )
        );
    }
}