package com.springai.springaifirstproject.AIChatbotWithMemory;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tutor")
public class TutorController {

    private final TutorService tutorService;

    public TutorController(TutorService tutorService) {
        this.tutorService = tutorService;
    }

    @PostMapping
    public String ask(
            @RequestParam String conversationId,
            @RequestParam(defaultValue = "Spring Boot") String topic,
            @RequestParam String question) {
        return tutorService.ask(conversationId, topic, question);
    }

    @DeleteMapping("/{conversationId}")
    public String clear(@PathVariable String conversationId) {
        tutorService.clear(conversationId);
        return "Cleared " + conversationId;
    }
}
