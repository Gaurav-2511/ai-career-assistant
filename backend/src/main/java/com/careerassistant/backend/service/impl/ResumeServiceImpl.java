package com.careerassistant.backend.service.impl;

import com.careerassistant.backend.dto.dtoResponse.ResumeUploadResponse;
import com.careerassistant.backend.exception.BadRequestException;
import com.careerassistant.backend.service.ResumeService;
import com.careerassistant.backend.service.ResumeTextPreprocessor;

import org.apache.tika.Tika;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Locale;

@Service
public class ResumeServiceImpl implements ResumeService {

    private static final Logger logger =
            LoggerFactory.getLogger(ResumeServiceImpl.class);

    private static final long MAX_FILE_SIZE = 5 * 1024 * 1024;

    private final Tika tika = new Tika();

    private final ResumeTextPreprocessor resumeTextPreprocessor;

    public ResumeServiceImpl(ResumeTextPreprocessor resumeTextPreprocessor) {
        this.resumeTextPreprocessor = resumeTextPreprocessor;
    }

    @Override
    public ResumeUploadResponse uploadResume(MultipartFile file) {

        // 1. Empty file validation
        if (file == null || file.isEmpty()) {
            throw new BadRequestException(
                    "Please upload a valid resume file."
            );
        }

        // 2. File size validation
        if (file.getSize() > MAX_FILE_SIZE) {
            throw new BadRequestException(
                    "File size must not exceed 5 MB."
            );
        }

        // 3. File name validation
        String fileName = file.getOriginalFilename();

        if (fileName == null || fileName.isBlank()) {
            throw new BadRequestException(
                    "File name is invalid."
            );
        }

        // 4. Sanitize file name
        String sanitizedFileName = fileName.replace("\\", "/");

        sanitizedFileName = sanitizedFileName.substring(
                sanitizedFileName.lastIndexOf('/') + 1
        );

        // 5. Extension validation
        int lastDotIndex = sanitizedFileName.lastIndexOf('.');

        if (lastDotIndex <= 0 ||
                lastDotIndex == sanitizedFileName.length() - 1) {

            throw new BadRequestException(
                    "Invalid file extension."
            );
        }

        String extension = sanitizedFileName
                .substring(lastDotIndex + 1)
                .toLowerCase(Locale.ROOT);

        if (!extension.equals("pdf") && !extension.equals("docx")) {
            throw new BadRequestException(
                    "Only PDF and DOCX files are allowed."
            );
        }

        // 6. MIME type validation
        String contentType = file.getContentType();

        boolean validPdf = extension.equals("pdf")
                && "application/pdf".equalsIgnoreCase(contentType);

        boolean validDocx = extension.equals("docx")
                && (
                "application/vnd.openxmlformats-officedocument.wordprocessingml.document"
                        .equalsIgnoreCase(contentType)
                        || "application/zip".equalsIgnoreCase(contentType)
        );

        if (!validPdf && !validDocx) {
            throw new BadRequestException(
                    "Invalid resume file type."
            );
        }

        // 7. Read file content
        byte[] fileBytes;

        try {
            fileBytes = file.getBytes();
        } catch (IOException exception) {
            logger.error("Unable to read uploaded file.", exception);

            throw new BadRequestException(
                    "Unable to read the uploaded resume file."
            );
        }

        // 8. Verify actual file content
        String detectedType = tika.detect(fileBytes);

        logger.info("File Extension: {}", extension);
        logger.info("MIME Type: {}", contentType);
        logger.info("Tika Detected Type: {}", detectedType);

        boolean actualPdf = extension.equals("pdf")
                && "application/pdf".equalsIgnoreCase(detectedType);

        boolean actualDocx = extension.equals("docx")
                && (
                "application/vnd.openxmlformats-officedocument.wordprocessingml.document"
                        .equalsIgnoreCase(detectedType)
                        || "application/zip".equalsIgnoreCase(detectedType)
                        || "application/x-tika-ooxml"
                        .equalsIgnoreCase(detectedType)
        );

        if (!actualPdf && !actualDocx) {
            throw new BadRequestException(
                    "Uploaded file content does not match its file extension."
            );
        }

        // 9. Extract resume text
        String extractedText;

        try {

            if (extension.equals("pdf")) {

                // PDF extraction using Apache PDFBox
                try (PDDocument document = Loader.loadPDF(fileBytes)) {

                    PDFTextStripper textStripper = new PDFTextStripper();

                    extractedText = textStripper.getText(document);
                }

            } else {

                // DOCX extraction using Apache POI
                try (XWPFDocument document = new XWPFDocument(
                        new ByteArrayInputStream(fileBytes))) {

                    StringBuilder text = new StringBuilder();

                    // Extract paragraphs
                    for (XWPFParagraph paragraph : document.getParagraphs()) {

                        if (!paragraph.getText().isBlank()) {
                            text.append(paragraph.getText())
                                    .append(System.lineSeparator());
                        }
                    }

                    // Extract tables
                    for (XWPFTable table : document.getTables()) {

                        for (XWPFTableRow row : table.getRows()) {

                            for (XWPFTableCell cell : row.getTableCells()) {

                                if (!cell.getText().isBlank()) {
                                    text.append(cell.getText()).append(" ");
                                }
                            }

                            text.append(System.lineSeparator());
                        }
                    }

                    extractedText = text.toString();
                }
            }

            logger.info(
                    "Extracted Text Length: {}",
                    extractedText.length()
            );

        } catch (Exception exception) {

            logger.error(
                    "Resume text extraction failed.",
                    exception
            );

            throw new BadRequestException(
                    "Unable to extract text from the resume."
            );
        }

        // 10. Check extracted text
        if (extractedText == null || extractedText.isBlank()) {
            throw new BadRequestException(
                    "No readable text found in the uploaded resume."
            );
        }

        // 11. Preprocess extracted resume text
        extractedText = resumeTextPreprocessor.preprocess(extractedText);

        logger.info(
                "Preprocessed Text Length: {}",
                extractedText.length()
        );

        // 12. Return upload response
        return new ResumeUploadResponse(
                sanitizedFileName,
                contentType,
                file.getSize(),
                extractedText
        );
    }
}
