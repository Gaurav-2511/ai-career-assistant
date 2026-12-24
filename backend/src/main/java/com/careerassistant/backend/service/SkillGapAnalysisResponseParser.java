package com.careerassistant.backend.service;

import com.careerassistant.backend.dto.dtoResponse.SkillGapAnalysisResponse;

public interface SkillGapAnalysisResponseParser {

    SkillGapAnalysisResponse parse(String jsonResponse);

}
