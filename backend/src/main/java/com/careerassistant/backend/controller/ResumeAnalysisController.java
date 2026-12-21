package com.careerassistant.backend.controller;

import com.careerassistant.backend.dto.dtoResponse.ResumeAnalysisResponse;
import com.careerassistant.backend.service.ResumeAnalysisService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/resume")
public class ResumeAnalysisController {

    private final ResumeAnalysisService resumeAnalysisService;

    public ResumeAnalysisController(
            ResumeAnalysisService resumeAnalysisService
    ) {
        this.resumeAnalysisService = resumeAnalysisService;
    }

    @PostMapping("/analyze")
    public ResponseEntity<ResumeAnalysisResponse> analyzeResume(
            @RequestBody ResumeAnalysisRequest request
    ) {

        ResumeAnalysisResponse response =
                resumeAnalysisService.analyzeResume(
                        request.resumeText()
                );

        return ResponseEntity.ok(response);
    }

    public record ResumeAnalysisRequest(String resumeText) {
    }
}
