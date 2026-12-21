
package com.careerassistant.backend.controller;

import com.careerassistant.backend.service.GeminiService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
public class GeminiTestController {

    private final GeminiService geminiService;

    public GeminiTestController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @PostMapping("/test")
    public String testGemini(@RequestBody String prompt) {
        return geminiService.generateContent(prompt);
    }
}
