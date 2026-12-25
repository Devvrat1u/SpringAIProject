package com.springai.springaifirstproject.TextTransformer;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/text")
public class TextTransformerController {

    private final TextTransformerService service;

    public TextTransformerController(TextTransformerService service) {
        this.service = service;
    }

    @PostMapping("/transform")
    public String transform(
            @RequestParam String text,
            @RequestParam String operation) {

        return service.transform(text, operation);
    }
}