package com.careerassistant.backend.controller;

import com.careerassistant.backend.dto.dtoRequest.JobMatchAnalysisRequest;
import com.careerassistant.backend.dto.dtoResponse.ApiResponse;
import com.careerassistant.backend.dto.dtoResponse.JobMatchAnalysisResponse;
import com.careerassistant.backend.dto.dtoResponse.ResumeUploadResponse;
import com.careerassistant.backend.service.JobMatchService;
import com.careerassistant.backend.service.ResumeService;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/job-match")
public class JobMatchController {

    private final JobMatchService jobMatchService;
    private final ResumeService resumeService;

    public JobMatchController(
            JobMatchService jobMatchService,
            ResumeService resumeService
    ) {
        this.jobMatchService = jobMatchService;
        this.resumeService = resumeService;
    }

    @PostMapping(
            value = "/analyze",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<ApiResponse<JobMatchAnalysisResponse>> analyzeJobMatch(
            @RequestParam("file") MultipartFile file,
            @RequestPart("request") JobMatchAnalysisRequest request
    ) {

        // 1. Upload resume and extract text
        ResumeUploadResponse uploadResponse =
                resumeService.uploadResume(file);

        // 2. Analyze resume against job description
        JobMatchAnalysisResponse analysisResponse =
                jobMatchService.analyzeJobMatch(
                        uploadResponse.getExtractedText(),
                        request.jobDescription()
                );

        // 3. Prepare API response
        ApiResponse<JobMatchAnalysisResponse> apiResponse =
                new ApiResponse<>(
                        true,
                        "Resume and job description matched successfully!",
                        analysisResponse
                );

        return new ResponseEntity<>(
                apiResponse,
                HttpStatus.OK
        );
    }
}
