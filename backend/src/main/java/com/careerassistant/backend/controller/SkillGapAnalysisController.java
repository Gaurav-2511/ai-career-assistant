package com.careerassistant.backend.controller;

import com.careerassistant.backend.dto.dtoResponse.SkillGapAnalysisResponse;
import com.careerassistant.backend.service.SkillGapAnalysisService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/skill-gap")
public class SkillGapAnalysisController {

    private final SkillGapAnalysisService skillGapAnalysisService;

    public SkillGapAnalysisController(
            SkillGapAnalysisService skillGapAnalysisService
    ) {
        this.skillGapAnalysisService = skillGapAnalysisService;
    }

    @PostMapping("/analyze")
    public ResponseEntity<SkillGapAnalysisResponse> analyzeSkillGap(
            @RequestBody SkillGapAnalysisRequest request
    ) {

        SkillGapAnalysisResponse response =
                skillGapAnalysisService.analyzeSkillGap(
                        request.targetRole(),
                        request.currentSkills(),
                        request.experienceLevel()
                );

        return ResponseEntity.ok(response);
    }

    public record SkillGapAnalysisRequest(
            String targetRole,
            List<String> currentSkills,
            String experienceLevel
    ) {
    }
}
