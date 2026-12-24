package com.careerassistant.backend.dto.dtoRequest;

import java.util.List;

public record CareerChatbotRequest(
        String message,
        List<ChatHistoryMessage> conversationHistory
) {

    public record ChatHistoryMessage(
            String role,
            String content
    ) {}

}