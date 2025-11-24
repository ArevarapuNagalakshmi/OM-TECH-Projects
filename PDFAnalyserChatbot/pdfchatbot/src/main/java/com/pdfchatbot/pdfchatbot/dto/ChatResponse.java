package com.pdfchatbot.pdfchatbot.dto;

import com.pdfchatbot.pdfchatbot.model.ChatMessage;


import java.util.List;
import java.util.Objects;


public class ChatResponse {
    private String answer;
    private List<ChatMessage> history;

    public ChatResponse(String answer, List<ChatMessage> history) {
        this.answer = answer;
        this.history = history;
    }

    public ChatResponse() {
        super();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ChatResponse that = (ChatResponse) o;
        return Objects.equals(answer, that.answer) && Objects.equals(history, that.history);
    }

    @Override
    public int hashCode() {
        return Objects.hash(answer, history);
    }

    @Override
    public String toString() {
        return "ChatResponse{" +
                "answer='" + answer + '\'' +
                ", history=" + history +
                '}';
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public List<ChatMessage> getHistory() {
        return history;
    }

    public void setHistory(List<ChatMessage> history) {
        this.history = history;
    }
}
