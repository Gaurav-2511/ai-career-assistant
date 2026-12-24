package com.careerassistant.backend.service;

import com.careerassistant.backend.dto.dtoResponse.JobMatchAnalysisResponse;

public interface JobMatchService {

    JobMatchAnalysisResponse analyzeJobMatch(
            String resumeText,
            String jobDescription
    );
}
