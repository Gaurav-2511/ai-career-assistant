package com.careerassistant.backend.service.impl;

import com.careerassistant.backend.dto.dtoRequest.CareerChatbotRequest;
import com.careerassistant.backend.dto.dtoResponse.CareerChatbotResponse;
import com.careerassistant.backend.service.CareerChatbotPromptBuilder;
import com.careerassistant.backend.service.CareerChatbotService;
import com.careerassistant.backend.service.GeminiService;
import org.springframework.stereotype.Service;

@Service
public class CareerChatbotServiceImpl implements CareerChatbotService {

    private static final int MAX_MESSAGE_LENGTH = 4000;
    private static final int MAX_HISTORY_MESSAGES = 20;
    private static final int MAX_HISTORY_MESSAGE_LENGTH = 4000;

    private final GeminiService geminiService;
    private final CareerChatbotPromptBuilder promptBuilder;

    public CareerChatbotServiceImpl(
            GeminiService geminiService,
            CareerChatbotPromptBuilder promptBuilder
    ) {
        this.geminiService = geminiService;
        this.promptBuilder = promptBuilder;
    }

    @Override
    public CareerChatbotResponse sendMessage(CareerChatbotRequest request) {

        validateRequest(request);

        String prompt = promptBuilder.buildPrompt(request);

        String aiReply = geminiService.generateContent(prompt);

        if (aiReply == null || aiReply.isBlank()) {
            throw new IllegalStateException(
                    "AI could not generate a response. Please try again."
            );
        }

        return new CareerChatbotResponse(aiReply.trim());
    }

    private void validateRequest(CareerChatbotRequest request) {

        if (request == null) {
            throw new IllegalArgumentException(
                    "Chatbot request cannot be empty."
            );
        }

        if (request.message() == null || request.message().isBlank()) {
            throw new IllegalArgumentException(
                    "Please enter a message."
            );
        }

        if (request.message().length() > MAX_MESSAGE_LENGTH) {
            throw new IllegalArgumentException(
                    "Message cannot exceed 4000 characters."
            );
        }

        if (request.conversationHistory() == null) {
            return;
        }

        if (request.conversationHistory().size() > MAX_HISTORY_MESSAGES) {
            throw new IllegalArgumentException(
                    "Conversation history cannot exceed 20 messages."
            );
        }

        for (CareerChatbotRequest.ChatHistoryMessage historyMessage
                : request.conversationHistory()) {

            if (historyMessage == null
                    || historyMessage.role() == null
                    || historyMessage.content() == null
                    || historyMessage.content().isBlank()) {

                throw new IllegalArgumentException(
                        "Invalid conversation history message."
                );
            }

            if (!historyMessage.role().equals("user")
                    && !historyMessage.role().equals("assistant")) {

                throw new IllegalArgumentException(
                        "Invalid conversation history role."
                );
            }

            if (historyMessage.content().length()
                    > MAX_HISTORY_MESSAGE_LENGTH) {

                throw new IllegalArgumentException(
                        "Each history message cannot exceed 4000 characters."
                );
            }
        }
    }
}