package com.careerassistant.backend.dto.dtoResponse;

import java.util.List;

public record ResumeAnalysisResponse(

        String experienceLevel,

        TechnicalSkills technicalSkills,

        List<String> strengths,

        List<String> weaknessesAndSkillGaps,

        List<RecommendedSkill> recommendedSkills,

        List<String> resumeImprovementSuggestions,

        String overallFeedback,

        String jobReadiness

) {

    public record TechnicalSkills(
            List<String> programmingLanguages,
            List<String> backendTechnologies,
            List<String> frontendTechnologies,
            List<String> databases,
            List<String> toolsAndPlatforms,
            List<String> testingTechnologies,
            List<String> otherRelevantSkills
    ) {
    }

    public record RecommendedSkill(
            String skillName,
            String priority,
            String reason
    ) {
    }
}
