
package com.careerassistant.backend.service.impl;

import com.careerassistant.backend.exception.GeminiApiException;
import com.careerassistant.backend.service.GeminiService;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.function.BiFunction;

@Service
public class GeminiServiceImpl implements GeminiService {

    private final BiFunction<String, GenerateContentConfig, String> contentGenerator;

    @Autowired

    public GeminiServiceImpl(Client geminiClient) {
        this.contentGenerator = (prompt, config) ->
                geminiClient.models.generateContent(
                        "gemini-3.5-flash-lite",
                        prompt,
                        config
                ).text();
    }

    // Package-private constructor for unit testing
    GeminiServiceImpl(
            BiFunction<String, GenerateContentConfig, String> contentGenerator) {
        this.contentGenerator = contentGenerator;
    }

    @Override
    public String generateContent(String prompt) {

        GenerateContentConfig config =
                GenerateContentConfig.builder()
                        .responseMimeType("application/json")
                        .candidateCount(1)
                        .build();

        try {
            String responseText = contentGenerator.apply(prompt, config);

            if (responseText == null || responseText.isBlank()) {
                throw new GeminiApiException(
                        "AI service returned an empty response. Please try again."
                );
            }

            return responseText;

        } catch (GeminiApiException exception) {
            throw exception;

        } catch (RuntimeException exception) {
            throw new GeminiApiException(
                    "AI service is temporarily unavailable. Please try again later.",
                    exception
            );
        }
    }
}
