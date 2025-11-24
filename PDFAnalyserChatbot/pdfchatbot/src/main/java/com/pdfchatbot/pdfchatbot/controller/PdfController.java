package com.pdfchatbot.pdfchatbot.controller;

import com.pdfchatbot.pdfchatbot.dto.ExtractResponse;
import com.pdfchatbot.pdfchatbot.dto.SummaryResponse;
import com.pdfchatbot.pdfchatbot.dto.UploadResponse;
import com.pdfchatbot.pdfchatbot.model.Document;
import com.pdfchatbot.pdfchatbot.services.ExtractService;
import com.pdfchatbot.pdfchatbot.services.PdfProcessingService;
import com.pdfchatbot.pdfchatbot.services.PdfStorageService;
import com.pdfchatbot.pdfchatbot.services.SummaryService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/pdf")
@CrossOrigin // allow frontend from different origi
public class PdfController {
    private final PdfProcessingService pdfProcessingService;
    private final PdfStorageService storageService;
    private final SummaryService summaryService;
    private final ExtractService extractService;

    public PdfController(PdfProcessingService pdfProcessingService,
                         PdfStorageService storageService,
                         SummaryService summaryService,
                         ExtractService extractService) {
        this.pdfProcessingService = pdfProcessingService;
        this.storageService = storageService;
        this.summaryService = summaryService;
        this.extractService = extractService;
    }

    // 1) Upload PDF + get summary
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public UploadResponse uploadPdf(@RequestParam("file") MultipartFile file) {
        String text = pdfProcessingService.extractText(file);
        Document doc = storageService.save(file.getOriginalFilename(), text);
        String summary = summaryService.generateAndSaveSummary(doc);

        return new UploadResponse(doc.getId(), doc.getFileName(), summary);
    }

    // 2) Get summary for existing document
    @GetMapping("/{id}/summary")
    public SummaryResponse getSummary(@PathVariable Long id) {
        String summary = summaryService.getSummary(id);
        return new SummaryResponse(id, summary);
    }

    // 3) Extract by heading/topic
    @GetMapping("/{id}/extract")
    public ExtractResponse extract(@PathVariable Long id,
                                   @RequestParam("heading") String heading) {
        String content = extractService.extractByHeading(id, heading);
        return new ExtractResponse(id, heading, content);
    }
}
