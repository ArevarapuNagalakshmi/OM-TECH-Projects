package com.pdfchatbot.pdfchatbot.controller;

import com.pdfchatbot.pdfchatbot.dto.ChatRequest;
import com.pdfchatbot.pdfchatbot.dto.ChatResponse;
import com.pdfchatbot.pdfchatbot.model.ChatMessage;
import com.pdfchatbot.pdfchatbot.services.ChatService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin
public class ChatController {
    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    // Ask question about a document
    @PostMapping("/{documentId}")
    public ChatResponse askQuestion(@PathVariable Long documentId,
                                    @RequestBody ChatRequest request) {
        String answer = chatService.askQuestion(documentId, request.getQuestion());
        List<ChatMessage> history = chatService.getHistory(documentId);
        return new ChatResponse(answer, history);
    }

    // Get conversation history
    @GetMapping("/{documentId}/history")
    public List<ChatMessage> getHistory(@PathVariable Long documentId) {
        return chatService.getHistory(documentId);
    }
}
