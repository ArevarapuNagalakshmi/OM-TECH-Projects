package com.pdfchatbot.pdfchatbot.dto;



import java.util.Objects;


public class SummaryResponse {
    private Long documentId;
    private String summary;

    public SummaryResponse(Long documentId, String summary) {
        this.documentId = documentId;
        this.summary = summary;
    }

    public SummaryResponse() {
        super();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SummaryResponse that = (SummaryResponse) o;
        return Objects.equals(documentId, that.documentId) && Objects.equals(summary, that.summary);
    }

    @Override
    public int hashCode() {
        return Objects.hash(documentId, summary);
    }

    @Override
    public String toString() {
        return "SummaryResponse{" +
                "documentId=" + documentId +
                ", summary='" + summary + '\'' +
                '}';
    }

    public Long getDocumentId() {
        return documentId;
    }

    public void setDocumentId(Long documentId) {
        this.documentId = documentId;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }
}
