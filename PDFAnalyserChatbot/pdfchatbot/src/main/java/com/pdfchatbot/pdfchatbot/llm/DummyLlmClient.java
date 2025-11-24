package com.pdfchatbot.pdfchatbot.llm;

import com.pdfchatbot.pdfchatbot.model.ChatMessage;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DummyLlmClient implements LlmClient {
    @Override
    public String summarize(String text) {
        if (text == null || text.isEmpty()) {
            return "No text found in the document.";
        }
        int max = Math.min(500, text.length());
        return "Summary (dummy): " + text.substring(0, max) + "...";
    }



    @Override
    public String answerQuestion(String documentText,
                                 String question,
                                 List<ChatMessage> history) {
        return "This is a dummy answer to: \"" + question +
                "\". Integrate a real LLM for better results.";
    }
}
