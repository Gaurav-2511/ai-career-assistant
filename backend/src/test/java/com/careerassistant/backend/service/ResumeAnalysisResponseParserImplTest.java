package com.careerassistant.backend.service;

import com.careerassistant.backend.dto.dtoResponse.ResumeAnalysisResponse;
import com.careerassistant.backend.service.impl.ResumeAnalysisResponseParserImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ResumeAnalysisResponseParserImplTest {

    private ResumeAnalysisResponseParserImpl parser;

    @BeforeEach
    void setUp() {
        parser = new ResumeAnalysisResponseParserImpl(
                new ObjectMapper()
        );
    }

    @Test
    void shouldParseValidJsonResponse() {

        String jsonResponse = """
                {
                  "experienceLevel": "Fresher",
                  "technicalSkills": {
                    "programmingLanguages": ["Java"],
                    "backendTechnologies": ["Spring Boot"],
                    "frontendTechnologies": ["Angular"],
                    "databases": ["MySQL"],
                    "toolsAndPlatforms": ["Git"],
                    "testingTechnologies": ["JUnit"],
                    "otherRelevantSkills": []
                  },
                  "strengths": ["Strong Java fundamentals"],
                  "weaknessesAndSkillGaps": ["Limited cloud experience"],
                  "recommendedSkills": [
                    {
                      "skillName": "Docker",
                      "priority": "High",
                      "reason": "Useful for application deployment"
                    }
                  ],
                  "resumeImprovementSuggestions": [
                    "Add measurable project achievements"
                  ],
                  "overallFeedback": "Good foundation for a fresher.",
                  "jobReadiness": "Entry-level ready"
                }
                """;

        ResumeAnalysisResponse response = parser.parse(jsonResponse);

        assertNotNull(response);
        assertEquals("Fresher", response.experienceLevel());
        assertEquals(
                List.of("Java"),
                response.technicalSkills().programmingLanguages()
        );
        assertEquals(
                "Docker",
                response.recommendedSkills().getFirst().skillName()
        );
        assertEquals(
                "Entry-level ready",
                response.jobReadiness()
        );
    }

    @Test
    void shouldThrowExceptionForInvalidJson() {

        String invalidJson = "{ invalid json }";

        assertThrows(
                IllegalArgumentException.class,
                () -> parser.parse(invalidJson)
        );
    }
}
