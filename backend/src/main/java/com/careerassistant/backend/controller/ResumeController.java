package com.careerassistant.backend.controller;

import com.careerassistant.backend.dto.dtoResponse.ApiResponse;
import com.careerassistant.backend.dto.dtoResponse.ResumeUploadResponse;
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

    public ResumeController(ResumeService resumeService) {
        this.resumeService = resumeService;
    }

    @PostMapping(
            value = "/upload",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<ApiResponse<ResumeUploadResponse>> uploadResume(
            @RequestParam("file") MultipartFile file
    ) {

        ResumeUploadResponse response =
                resumeService.uploadResume(file);

        ApiResponse<ResumeUploadResponse> apiResponse =
                new ApiResponse<>(
                        true,
                        "Resume uploaded successfully!",
                        response
                );

        return new ResponseEntity<>(
                apiResponse,
                HttpStatus.OK
        );
    }
}
