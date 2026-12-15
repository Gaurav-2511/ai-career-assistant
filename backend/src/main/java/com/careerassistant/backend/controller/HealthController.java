
package com.careerassistant.backend.controller;

import com.careerassistant.backend.dto.dtoResponse.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HealthController {

    @GetMapping("/health")
    public ApiResponse<Void> healthCheck() {

        return new ApiResponse<>(
                true,
                "AI Career Assistant Backend is running!",
                null
        );
    }
}
