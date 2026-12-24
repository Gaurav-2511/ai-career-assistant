package com.careerassistant.backend.service;

import com.careerassistant.backend.dto.dtoRequest.CareerChatbotRequest;
import com.careerassistant.backend.dto.dtoResponse.CareerChatbotResponse;

public interface CareerChatbotService {

    CareerChatbotResponse sendMessage(CareerChatbotRequest request);

}