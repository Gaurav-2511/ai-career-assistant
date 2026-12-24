package com.careerassistant.backend.service;

import com.careerassistant.backend.dto.dtoRequest.CareerChatbotRequest;

public interface CareerChatbotPromptBuilder {

    String buildPrompt(CareerChatbotRequest request);
}
