package com.pdfchatbot.pdfchatbot.dto;

import java.util.Objects;

public class ChatRequest {
    private String question;

    public ChatRequest(String question) {
        this.question = question;
    }

    public ChatRequest() {
        super();
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ChatRequest that = (ChatRequest) o;
        return Objects.equals(question, that.question);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(question);
    }

    @Override
    public String toString() {
        return "ChatRequest{" +
                "question='" + question + '\'' +
                '}';
    }
}
