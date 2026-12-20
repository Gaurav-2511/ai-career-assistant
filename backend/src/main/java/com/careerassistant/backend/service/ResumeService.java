package com.careerassistant.backend.service;

import com.careerassistant.backend.dto.dtoResponse.ResumeUploadResponse;
import org.springframework.web.multipart.MultipartFile;

public interface ResumeService {
    ResumeUploadResponse uploadResume(MultipartFile file);
}
