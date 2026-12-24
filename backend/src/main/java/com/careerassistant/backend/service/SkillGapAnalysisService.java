package com.careerassistant.backend.service;

import com.careerassistant.backend.dto.dtoResponse.SkillGapAnalysisResponse;

import java.util.List;

public interface SkillGapAnalysisService {

    SkillGapAnalysisResponse analyzeSkillGap(
            String targetRole,
            List<String> currentSkills,
            String experienceLevel
    );
}
