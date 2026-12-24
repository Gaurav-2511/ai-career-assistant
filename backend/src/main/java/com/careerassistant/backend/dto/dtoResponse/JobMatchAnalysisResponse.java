package com.careerassistant.backend.dto.dtoResponse;

import java.util.List;

public record JobMatchAnalysisResponse(
        int matchPercentage,
        List<String> matchedSkills,
        List<MissingSkill> missingSkills,
        List<String> relevantExperience,
        List<String> strengths,
        List<String> improvementSuggestions,
        String overallFeedback
) {
    public record MissingSkill(
            String skillName,
            String importance,
            String reason
    ) {}
}
