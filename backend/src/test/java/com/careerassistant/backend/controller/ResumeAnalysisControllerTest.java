
package com.careerassistant.backend.controller;

import com.careerassistant.backend.dto.dtoResponse.ResumeAnalysisResponse;
import com.careerassistant.backend.service.ResumeAnalysisService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ResumeAnalysisControllerTest {

    @Mock
    private ResumeAnalysisService resumeAnalysisService;

    @InjectMocks
    private ResumeAnalysisController resumeAnalysisController;

    @Test
    void analyzeResume_ShouldReturnAnalysisResponse() {

        // Arrange
        String resumeText = "Java Developer Fresher";

        ResumeAnalysisResponse expectedResponse =
                new ResumeAnalysisResponse(
                        "Fresher",
                        new ResumeAnalysisResponse.TechnicalSkills(
                                List.of("Java"),
                                List.of("Spring Boot"),
                                List.of("Angular"),
                                List.of("MySQL"),
                                List.of(),
                                List.of(),
                                List.of()
                        ),
                        List.of("Good technical foundation"),
                        List.of("Limited project details"),
                        List.of(),
                        List.of("Add more project details"),
                        "Good starting profile.",
                        "Entry-level ready"
                );

        when(resumeAnalysisService.analyzeResume(resumeText))
                .thenReturn(expectedResponse);

        ResumeAnalysisController.ResumeAnalysisRequest request =
                new ResumeAnalysisController.ResumeAnalysisRequest(resumeText);

        // Act
        ResponseEntity<ResumeAnalysisResponse> response =
                resumeAnalysisController.analyzeResume(request);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(expectedResponse, response.getBody());

        verify(resumeAnalysisService).analyzeResume(resumeText);
    }
}
