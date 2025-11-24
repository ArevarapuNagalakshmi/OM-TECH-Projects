package com.pdfchatbot.pdfchatbot.dto;

import java.util.Objects;
public class ExtractResponse {
    private Long documentId;
    private String heading;
    private String extractedContent;

    public ExtractResponse(Long documentId, String heading, String extractedContent) {
        this.documentId = documentId;
        this.heading = heading;
        this.extractedContent = extractedContent;
    }

    public ExtractResponse() {
        super();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ExtractResponse that = (ExtractResponse) o;
        return Objects.equals(documentId, that.documentId) && Objects.equals(heading, that.heading) && Objects.equals(extractedContent, that.extractedContent);
    }

    @Override
    public int hashCode() {
        return Objects.hash(documentId, heading, extractedContent);
    }

    @Override
    public String toString() {
        return "ExtractResponse{" +
                "documentId=" + documentId +
                ", heading='" + heading + '\'' +
                ", extractedContent='" + extractedContent + '\'' +
                '}';
    }

    public Long getDocumentId() {
        return documentId;
    }

    public void setDocumentId(Long documentId) {
        this.documentId = documentId;
    }

    public String getHeading() {
        return heading;
    }

    public void setHeading(String heading) {
        this.heading = heading;
    }

    public String getExtractedContent() {
        return extractedContent;
    }

    public void setExtractedContent(String extractedContent) {
        this.extractedContent = extractedContent;
    }
}
