package com.ApplicationStructure.ApplicationStructure.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/scraper")
public class ScraperController {

    @GetMapping
    public String scraperHome() {
        return "scraper"; // create scraper.html
    }
}
