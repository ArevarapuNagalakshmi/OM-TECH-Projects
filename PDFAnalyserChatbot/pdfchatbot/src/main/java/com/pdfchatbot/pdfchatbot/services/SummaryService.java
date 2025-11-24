package com.pdfchatbot.pdfchatbot.services;

import com.pdfchatbot.pdfchatbot.llm.LlmClient;
import com.pdfchatbot.pdfchatbot.model.Document;
import org.springframework.stereotype.Service;

@Service
public class SummaryService {
    private final LlmClient llmClient;
    private final PdfStorageService storageService;

    public SummaryService(LlmClient llmClient, PdfStorageService storageService) {
        this.llmClient = llmClient;
        this.storageService = storageService;
    }

    public String generateAndSaveSummary(Document doc) {
        String summary = llmClient.summarize(doc.getTextContent());
        doc.setSummary(summary);
        storageService.update(doc);
        return summary;
    }

    public String getSummary(Long documentId) {
        Document doc = storageService.findById(documentId)
                .orElseThrow(() -> new RuntimeException("Document not found"));
        if (doc.getSummary() == null) {
            return generateAndSaveSummary(doc);
        }
        return doc.getSummary();
    }
}
