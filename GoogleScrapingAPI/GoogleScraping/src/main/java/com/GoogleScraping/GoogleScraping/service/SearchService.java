package com.GoogleScraping.GoogleScraping.service;

import com.GoogleScraping.GoogleScraping.dto.SearchResult;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;

@Service
public class SearchService {

    // Give safe defaults so app won't crash if properties are missing
    @Value("${search.api.url:https://www.googleapis.com/customsearch/v1}")
    private String searchApiUrl;

    @Value("${search.api.key:}")
    private String apiKey;

    @Value("${search.api.cx:}")
    private String cx;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public List<SearchResult> search(String query, int maxResults) {
        List<SearchResult> results = new ArrayList<>();

        try {
            // If key/cx are empty, just return empty list (avoid runtime crash)
            if (apiKey == null || apiKey.isBlank() || cx == null || cx.isBlank()) {
                System.out.println("WARNING: search.api.key or search.api.cx is not configured.");
                return results;
            }

            String url = UriComponentsBuilder
                    .fromUriString(searchApiUrl)   // compatible method
                    .queryParam("key", apiKey)
                    .queryParam("cx", cx)
                    .queryParam("q", query)
                    .toUriString();

            String response = restTemplate.getForObject(url, String.class);

            if (response == null) {
                return results;
            }

            JsonNode root = objectMapper.readTree(response);
            JsonNode items = root.get("items");

            if (items != null && items.isArray()) {
                int count = 0;
                for (JsonNode item : items) {
                    if (count >= maxResults) break;

                    String title = item.get("title").asText("");
                    String link = item.get("link").asText("");

                    results.add(new SearchResult(title, link));
                    count++;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return results;
    }
}
