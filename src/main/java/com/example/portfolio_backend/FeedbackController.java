package com.example.portfolio_backend;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/feedback")
public class FeedbackController {

    private final List<Feedback> feedbackList = new ArrayList<>();

    @CrossOrigin
    @PostMapping
    public String save(@RequestBody Feedback feedback) {
        feedbackList.add(feedback);
        return "Thank you for your feedback";
    }

    @GetMapping
    public List<Feedback> all() {
        return feedbackList;
    }
}