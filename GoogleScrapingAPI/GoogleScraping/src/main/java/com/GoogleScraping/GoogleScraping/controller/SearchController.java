package com.GoogleScraping.GoogleScraping.controller;

import com.GoogleScraping.GoogleScraping.dto.SearchResult;
import com.GoogleScraping.GoogleScraping.service.SearchService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/search")
@CrossOrigin(origins = "http://localhost:3000")
public class SearchController {
    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    @GetMapping
    public List<SearchResult> search(
            @RequestParam String query,
            @RequestParam(defaultValue = "10") int limit
    ) {
        int max = Math.min(limit, 10); // to ensure between 1 and 10
        return searchService.search(query, max);
    }
}
