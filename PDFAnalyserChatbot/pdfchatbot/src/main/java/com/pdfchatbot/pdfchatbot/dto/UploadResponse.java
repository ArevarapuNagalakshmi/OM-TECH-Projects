package com.pdfchatbot.pdfchatbot.dto;

import jakarta.persistence.Entity;


import java.util.Objects;


public class UploadResponse {
    private Long documentId;
    private String fileName;
    private String summary;

    public UploadResponse(Long documentId, String fileName, String summary) {
        this.documentId = documentId;
        this.fileName = fileName;
        this.summary = summary;
    }

    public UploadResponse() {
        super();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        UploadResponse that = (UploadResponse) o;
        return Objects.equals(documentId, that.documentId) && Objects.equals(fileName, that.fileName) && Objects.equals(summary, that.summary);
    }

    @Override
    public int hashCode() {
        return Objects.hash(documentId, fileName, summary);
    }

    @Override
    public String toString() {
        return "UploadResponse{" +
                "documentId=" + documentId +
                ", fileName='" + fileName + '\'' +
                ", summary='" + summary + '\'' +
                '}';
    }

    public Long getDocumentId() {
        return documentId;
    }

    public void setDocumentId(Long documentId) {
        this.documentId = documentId;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }
}
