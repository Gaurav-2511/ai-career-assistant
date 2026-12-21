package com.careerassistant.backend.controller;

import com.careerassistant.backend.dto.dtoResponse.ApiResponse;
import com.careerassistant.backend.dto.dtoResponse.ResumeAnalysisResponse;
import com.careerassistant.backend.dto.dtoResponse.ResumeUploadResponse;
import com.careerassistant.backend.service.ResumeAnalysisService;
import com.careerassistant.backend.service.ResumeService;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/resume")
public class ResumeController {

    private final ResumeService resumeService;
    private final ResumeAnalysisService resumeAnalysisService;

    public ResumeController(ResumeService resumeService, ResumeAnalysisService resumeAnalysisService) {
        this.resumeService = resumeService;
        this.resumeAnalysisService = resumeAnalysisService;
    }

    @PostMapping(
            value = "/upload-and-analyze",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<ApiResponse<ResumeAnalysisResponse>> uploadAndAnalyzeResume(
            @RequestParam("file") MultipartFile file
    ) {

        // 1. Upload resume and extract text
        ResumeUploadResponse uploadResponse =
                resumeService.uploadResume(file);

        // 2. Analyze extracted resume text using Gemini
        ResumeAnalysisResponse analysisResponse =
                resumeAnalysisService.analyzeResume(
                        uploadResponse.getExtractedText()
                );

        // 3. Prepare API response
        ApiResponse<ResumeAnalysisResponse> apiResponse =
                new ApiResponse<>(
                        true,
                        "Resume uploaded and analyzed successfully!",
                        analysisResponse
                );

        return new ResponseEntity<>(
                apiResponse,
                HttpStatus.OK
        );
    }
}
