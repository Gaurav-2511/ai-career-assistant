
package com.careerassistant.backend.service.impl;

import com.careerassistant.backend.exception.GeminiApiException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GeminiServiceImplTest {

    @Test
    void generateContentShouldThrowGeminiApiExceptionWhenApiFails() {

        GeminiServiceImpl geminiService =
                new GeminiServiceImpl((prompt, config) -> {
                    throw new RuntimeException("Simulated API failure");
                });

        GeminiApiException exception = assertThrows(
                GeminiApiException.class,
                () -> geminiService.generateContent("Test prompt")
        );

        assertEquals(
                "AI service is temporarily unavailable. Please try again later.",
                exception.getMessage()
        );
    }
}
