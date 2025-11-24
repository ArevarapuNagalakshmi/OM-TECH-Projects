package com.pdfchatbot.pdfchatbot.services;

import com.pdfchatbot.pdfchatbot.model.Document;
import org.springframework.stereotype.Service;

@Service
public class ExtractService {
    private final PdfStorageService storageService;

    public ExtractService(PdfStorageService storageService) {
        this.storageService = storageService;
    }

    public String extractByHeading(Long documentId, String heading) {
        Document doc = storageService.findById(documentId)
                .orElseThrow(() -> new RuntimeException("Document not found"));

        String text = doc.getTextContent();
        if (text == null) {
            return "No content available.";
        }

        String lower = text.toLowerCase();
        String headingLower = heading.toLowerCase();

        int index = lower.indexOf(headingLower);
        if (index == -1) {
            return "Heading/topic not found in the document.";
        }

        // Return some characters after the heading (basic approach)
        int start = Math.max(0, index);
        int end = Math.min(text.length(), index + 2000); // 2000 chars window
        return text.substring(start, end);
    }
}
