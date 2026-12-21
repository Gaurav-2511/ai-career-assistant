package com.careerassistant.backend.service;

import com.careerassistant.backend.dto.dtoResponse.ResumeAnalysisResponse;
import com.careerassistant.backend.service.impl.ResumeAnalysisServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ResumeAnalysisServiceImplTest {

    private GeminiService geminiService;
    private ResumeAnalysisPromptBuilder promptBuilder;
    private ResumeAnalysisResponseParser responseParser;

    private ResumeAnalysisServiceImpl resumeAnalysisService;

    @BeforeEach
    void setUp() {

        geminiService = mock(GeminiService.class);
        promptBuilder = mock(ResumeAnalysisPromptBuilder.class);
        responseParser = mock(ResumeAnalysisResponseParser.class);

        resumeAnalysisService = new ResumeAnalysisServiceImpl(
                geminiService,
                promptBuilder,
                responseParser
        );
    }

    @Test
    void shouldAnalyzeResumeSuccessfully() {

        String resumeText = "Java Developer with Spring Boot skills.";
        String prompt = "Analyze this resume.";
        String jsonResponse = "{\"experienceLevel\":\"Fresher\"}";

        ResumeAnalysisResponse expectedResponse =
                new ResumeAnalysisResponse(
                        "Fresher",
                        new ResumeAnalysisResponse.TechnicalSkills(
                                List.of("Java"),
                                List.of("Spring Boot"),
                                List.of(),
                                List.of(),
                                List.of(),
                                List.of(),
                                List.of()
                        ),
                        List.of("Strong Java fundamentals"),
                        List.of(),
                        List.of(),
                        List.of(),
                        "Good foundation for a fresher.",
                        "Entry-level ready"
                );

        when(promptBuilder.buildPrompt(resumeText))
                .thenReturn(prompt);

        when(geminiService.generateContent(prompt))
                .thenReturn(jsonResponse);

        when(responseParser.parse(jsonResponse))
                .thenReturn(expectedResponse);

        ResumeAnalysisResponse actualResponse =
                resumeAnalysisService.analyzeResume(resumeText);

        assertNotNull(actualResponse);
        assertEquals("Fresher", actualResponse.experienceLevel());

        verify(promptBuilder).buildPrompt(resumeText);
        verify(geminiService).generateContent(prompt);
        verify(responseParser).parse(jsonResponse);
    }

    @Test
    void shouldThrowExceptionForEmptyResumeText() {

        assertThrows(
                IllegalArgumentException.class,
                () -> resumeAnalysisService.analyzeResume(" ")
        );

        verifyNoInteractions(
                promptBuilder,
                geminiService,
                responseParser
        );
    }
}
