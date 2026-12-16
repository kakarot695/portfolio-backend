package com.example.portfolio_backend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/chat")
public class ChatController {

    @GetMapping
    public String chat(@RequestParam String message) {
        return "You asked: " + message + ". The real AI is coming soon.";
    }
} 
