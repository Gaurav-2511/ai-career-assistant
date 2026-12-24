package com.careerassistant.backend.service;

import com.careerassistant.backend.dto.dtoResponse.JobMatchAnalysisResponse;

public interface JobMatchResponseParser {

    JobMatchAnalysisResponse parse(String jsonResponse);

}
