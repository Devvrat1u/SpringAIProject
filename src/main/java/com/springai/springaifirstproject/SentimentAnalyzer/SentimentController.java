package com.springai.springaifirstproject.SentimentAnalyzer;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sentiment")
public class SentimentController {

    private final SentimentService sentimentService;

    public SentimentController(SentimentService sentimentService) {
        this.sentimentService = sentimentService;
    }

    @PostMapping
    public SentimentResponse analyze(
            @RequestBody SentimentRequest request) {

        return sentimentService.analyze(request.feedback());
    }
}