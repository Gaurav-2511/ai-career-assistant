package com.careerassistant.backend.service.impl;

import com.careerassistant.backend.service.GeminiService;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentConfig;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.stereotype.Service;

@Service
public class GeminiServiceImpl implements GeminiService {

    private final Client geminiClient;

    public GeminiServiceImpl(Client geminiClient) {
        this.geminiClient = geminiClient;
    }

    @Override
    public String generateContent(String prompt) {

        GenerateContentConfig config =
                GenerateContentConfig.builder()
                        .responseMimeType("application/json")
                        .candidateCount(1)
                        .build();

        GenerateContentResponse response =
                geminiClient.models.generateContent(
                        "gemini-3.5-flash-lite",
                        prompt,
                        config
                );

        return response.text();
    }
}
