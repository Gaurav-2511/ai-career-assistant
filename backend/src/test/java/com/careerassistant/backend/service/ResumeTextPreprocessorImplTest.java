
package com.careerassistant.backend.service;

import com.careerassistant.backend.service.impl.ResumeTextPreprocessorImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ResumeTextPreprocessorImplTest {

    private ResumeTextPreprocessorImpl preprocessor;

    @BeforeEach
    void setUp() {
        preprocessor = new ResumeTextPreprocessorImpl();
    }

    @Test
    void shouldReturnEmptyStringWhenInputIsNull() {

        String result = preprocessor.preprocess(null);

        assertEquals("", result);
    }

    @Test
    void shouldReturnEmptyStringWhenInputIsBlank() {

        String result = preprocessor.preprocess("   ");

        assertEquals("", result);
    }

    @Test
    void shouldNormalizeLineEndings() {

        String input = "Java\r\nSpring Boot\rAngular";

        String expected = "Java\nSpring Boot\nAngular";

        String result = preprocessor.preprocess(input);

        assertEquals(expected, result);
    }

    @Test
    void shouldReplaceTabsWithSpaces() {

        String input = "Java\tSpring Boot\tAngular";

        String expected = "Java Spring Boot Angular";

        String result = preprocessor.preprocess(input);

        assertEquals(expected, result);
    }

    @Test
    void shouldRemoveMultipleSpaces() {

        String input = "Java    Spring Boot     Angular";

        String expected = "Java Spring Boot Angular";

        String result = preprocessor.preprocess(input);

        assertEquals(expected, result);
    }

    @Test
    void shouldPreserveMeaningfulParagraphBreaks() {

        String input = "Career Objective\n\nTechnical Skills";

        String expected = "Career Objective\n\nTechnical Skills";

        String result = preprocessor.preprocess(input);

        assertEquals(expected, result);
    }

    @Test
    void shouldRemoveExcessiveBlankLines() {

        String input = "Career Objective\n\n\n\nTechnical Skills";

        String expected = "Career Objective\n\nTechnical Skills";

        String result = preprocessor.preprocess(input);

        assertEquals(expected, result);
    }

    @Test
    void shouldTrimLeadingAndTrailingSpaces() {

        String input = "   Java Developer   ";

        String expected = "Java Developer";

        String result = preprocessor.preprocess(input);

        assertEquals(expected, result);
    }

    @Test
    void shouldCleanCompleteResumeText() {

        String input = """
                GAURAV   LAHAMAGE


                Java    Developer

                TECHNICAL SKILLS


                Java     Spring Boot     Angular
                """;

        String expected = """
                GAURAV LAHAMAGE

                Java Developer

                TECHNICAL SKILLS

                Java Spring Boot Angular
                """.trim();

        String result = preprocessor.preprocess(input);

        assertEquals(expected, result);
    }
}
