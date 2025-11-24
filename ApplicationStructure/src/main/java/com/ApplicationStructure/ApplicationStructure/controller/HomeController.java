package com.ApplicationStructure.ApplicationStructure.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String index() {
        return "index"; // landing page
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard"; // after login – show links to modules
    }
}

