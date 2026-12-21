
package com.careerassistant.backend.service;

import com.careerassistant.backend.service.impl.ResumeAnalysisPromptBuilderImpl;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ResumeAnalysisPromptBuilderImplTest {

    private final ResumeAnalysisPromptBuilderImpl promptBuilder =
            new ResumeAnalysisPromptBuilderImpl();

    @Test
    void shouldBuildResumeAnalysisPrompt() {

        String resumeText = "Java Developer with Spring Boot skills.";

        String prompt = promptBuilder.buildPrompt(resumeText);

        assertNotNull(prompt);
        assertTrue(prompt.contains("expert technical recruiter"));
        assertTrue(prompt.contains("Java Full Stack Developer"));
        assertTrue(prompt.contains(resumeText));
        assertTrue(prompt.contains("Never invent experience"));
    }
}
