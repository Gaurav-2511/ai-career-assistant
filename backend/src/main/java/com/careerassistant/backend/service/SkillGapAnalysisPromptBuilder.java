package com.careerassistant.backend.service;

import java.util.List;

public interface SkillGapAnalysisPromptBuilder {

    String buildPrompt(
            String targetRole,
            List<String> currentSkills,
            String experienceLevel
    );
}
