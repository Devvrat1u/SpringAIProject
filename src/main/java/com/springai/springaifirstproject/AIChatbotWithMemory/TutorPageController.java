package com.springai.springaifirstproject.AIChatbotWithMemory;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TutorPageController {
    @GetMapping("/page")
    public String tutorPage() {
        return "tutor";
    }
}
