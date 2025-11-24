package com.pdfchatbot.pdfchatbot.model;



import java.util.Objects;


public class Document {
    private Long id;
    private String fileName;
    private String textContent;
    private String summary;

    public Document(Long id, String fileName, String textContent, String summary) {
        this.id = id;
        this.fileName = fileName;
        this.textContent = textContent;
        this.summary = summary;
    }

    public Document() {
        super();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Document document = (Document) o;
        return Objects.equals(id, document.id) && Objects.equals(fileName, document.fileName) && Objects.equals(textContent, document.textContent) && Objects.equals(summary, document.summary);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, fileName, textContent, summary);
    }

    @Override
    public String toString() {
        return "Document{" +
                "id=" + id +
                ", fileName='" + fileName + '\'' +
                ", textContent='" + textContent + '\'' +
                ", summary='" + summary + '\'' +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getTextContent() {
        return textContent;
    }

    public void setTextContent(String textContent) {
        this.textContent = textContent;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }
}
