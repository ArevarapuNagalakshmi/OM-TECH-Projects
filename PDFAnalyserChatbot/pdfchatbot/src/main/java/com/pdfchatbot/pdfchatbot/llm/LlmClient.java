package com.pdfchatbot.pdfchatbot.llm;

import com.pdfchatbot.pdfchatbot.model.ChatMessage;

import java.util.List;

public interface LlmClient {
    String summarize(String text);

    String answerQuestion(String documentText,
                          String question,
                          List<ChatMessage> history);
}
