package com.springai.springaifirstproject.SentimentAnalyzer;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SentimentPageController {
    @GetMapping("/sentiment")
    public String page() {
        return "sentiment";
    }
}
