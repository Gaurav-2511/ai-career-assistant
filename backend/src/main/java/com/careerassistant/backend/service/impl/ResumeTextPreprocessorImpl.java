package com.careerassistant.backend.service.impl;

import com.careerassistant.backend.service.ResumeTextPreprocessor;
import org.springframework.stereotype.Service;

@Service
public class ResumeTextPreprocessorImpl implements ResumeTextPreprocessor {

    @Override
    public String preprocess(String rawText) {

        // 1. Handle null or empty text
        if (rawText == null || rawText.isBlank()) {
            return "";
        }

        // 2. Normalize line endings
        String cleanedText = rawText
                .replace("\r\n", "\n")
                .replace("\r", "\n");

        // 3. Replace tabs with spaces
        cleanedText = cleanedText.replace("\t", " ");

        // 4. Remove multiple spaces
        cleanedText = cleanedText.replaceAll(" {2,}", " ");

        // 5. Remove spaces before line breaks
        cleanedText = cleanedText.replaceAll(" +\\n", "\n");

        // 6. Remove unnecessary blank lines
        cleanedText = cleanedText.replaceAll("\n{3,}", "\n\n");

        // 7. Remove leading and trailing spaces
        cleanedText = cleanedText.trim();

        return cleanedText;
    }
}