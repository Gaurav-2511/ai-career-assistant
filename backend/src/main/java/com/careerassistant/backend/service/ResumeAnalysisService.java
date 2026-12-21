package com.careerassistant.backend.service;

import com.careerassistant.backend.dto.dtoResponse.ResumeAnalysisResponse;

public interface ResumeAnalysisService {

    ResumeAnalysisResponse analyzeResume(String resumeText);

}
