package com.careerassistant.backend.service;

import com.careerassistant.backend.dto.dtoResponse.ResumeAnalysisResponse;

public interface ResumeAnalysisResponseParser {

    ResumeAnalysisResponse parse(String jsonResponse);
}
