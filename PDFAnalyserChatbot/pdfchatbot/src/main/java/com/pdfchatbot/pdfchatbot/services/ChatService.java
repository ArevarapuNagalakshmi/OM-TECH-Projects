package com.pdfchatbot.pdfchatbot.services;

import com.pdfchatbot.pdfchatbot.llm.LlmClient;
import com.pdfchatbot.pdfchatbot.model.ChatMessage;
import com.pdfchatbot.pdfchatbot.model.Document;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ChatService {

    private final LlmClient llmClient;
    private final PdfStorageService storageService;

    // In-memory chat history per document
    private final Map<Long, List<ChatMessage>> historyMap = new ConcurrentHashMap<>();

    public ChatService(LlmClient llmClient, PdfStorageService storageService) {
        this.llmClient = llmClient;
        this.storageService = storageService;
    }

    public List<ChatMessage> getHistory(Long documentId) {
        return historyMap.computeIfAbsent(documentId, id -> new ArrayList<>());
    }

    public String askQuestion(Long documentId, String question) {
        Document doc = storageService.findById(documentId)
                .orElseThrow(() -> new RuntimeException("Document not found"));

        List<ChatMessage> history = getHistory(documentId);
        history.add(new ChatMessage("user", question));

        String answer = llmClient.answerQuestion(doc.getTextContent(), question, history);
        history.add(new ChatMessage("assistant", answer));

        return answer;
    }
}
