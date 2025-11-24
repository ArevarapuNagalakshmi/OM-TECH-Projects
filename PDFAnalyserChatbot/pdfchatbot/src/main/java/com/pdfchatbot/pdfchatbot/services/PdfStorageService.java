package com.pdfchatbot.pdfchatbot.services;

import com.pdfchatbot.pdfchatbot.model.Document;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PdfStorageService {
    private final Map<Long, Document> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public Document save(String fileName, String textContent) {
        Long id = idGenerator.getAndIncrement();
        Document doc = new Document();
        doc.setId(id);
        doc.setFileName(fileName);
        doc.setTextContent(textContent);
        store.put(id, doc);
        return doc;
    }

    public Optional<Document> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public Collection<Document> findAll() {
        return store.values();
    }

    public void update(Document document) {
        store.put(document.getId(), document);
    }
}
