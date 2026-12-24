package com.careerassistant.backend.service;

public interface JobMatchPromptBuilder {

    String buildPrompt(String resumeText, String jobDescription);

}
