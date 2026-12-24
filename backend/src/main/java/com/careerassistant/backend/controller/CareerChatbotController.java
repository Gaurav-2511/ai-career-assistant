package com.careerassistant.backend.controller;

import com.careerassistant.backend.dto.dtoRequest.CareerChatbotRequest;
import com.careerassistant.backend.dto.dtoResponse.ApiResponse;
import com.careerassistant.backend.dto.dtoResponse.CareerChatbotResponse;
import com.careerassistant.backend.service.CareerChatbotService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chatbot")
public class CareerChatbotController {

    private final CareerChatbotService careerChatbotService;

    public CareerChatbotController(
            CareerChatbotService careerChatbotService
    ) {
        this.careerChatbotService = careerChatbotService;
    }

    @PostMapping("/message")
    public ResponseEntity<ApiResponse<CareerChatbotResponse>> sendMessage(
            @RequestBody CareerChatbotRequest request
    ) {

        CareerChatbotResponse response =
                careerChatbotService.sendMessage(request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Career chatbot response generated successfully.",
                        response
                )
        );
    }
}