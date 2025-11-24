package com.ApplicationStructure.ApplicationStructure.controller;

import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiController {

    @GetMapping("/sample")
    public Map<String, Object> getSample() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Hello, this is JSON data from backend!");
        response.put("success", true);
        return response;
    }

    @PostMapping("/send")
    public Map<String, Object> receiveData(@RequestBody Map<String, Object> body) {
        Map<String, Object> response = new HashMap<>();
        response.put("status", true);
        response.put("message", "Data received successfully!");
        response.put("received", body);
        return response;
    }
}

