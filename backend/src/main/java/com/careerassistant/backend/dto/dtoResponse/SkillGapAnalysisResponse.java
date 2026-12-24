package com.careerassistant.backend.dto.dtoResponse;

import java.util.List;

public record SkillGapAnalysisResponse(

        String targetRole,

        String experienceLevel,

        List<String> currentSkills,

        List<String> requiredSkills,

        List<String> matchedSkills,

        List<MissingSkill> missingSkills,

        List<LearningRecommendation> learningRecommendations,

        List<LearningRoadmapStep> learningRoadmap,

        String careerReadiness

) {

    public record MissingSkill(
            String skillName,
            String priority,
            String reason
    ) {
    }

    public record LearningRecommendation(
            String skillName,
            String learningObjective,
            String estimatedDuration,
            String priority
    ) {
    }

    public record LearningRoadmapStep(
            String phase,
            String duration,
            List<String> topics,
            String expectedOutcome
    ) {
    }
}
