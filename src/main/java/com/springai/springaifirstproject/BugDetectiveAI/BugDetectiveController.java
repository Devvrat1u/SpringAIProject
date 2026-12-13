package com.springai.springaifirstproject.BugDetectiveAI;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BugDetectiveController {

    private final BugDetectiveService bugDetectiveService;

    public BugDetectiveController(BugDetectiveService bugDetectiveService) {
        this.bugDetectiveService = bugDetectiveService;
    }

    @GetMapping("/bug-detective")
    public String showPage() {
        return "bug-detective";
    }

    @PostMapping("/bug-detective/analyze")
    public String analyzeCode(
            @RequestParam String code,
            @RequestParam(required = false) String errorMessage,
            @RequestParam String experienceLevel,
            Model model) {

        model.addAttribute("code", code);
        model.addAttribute("errorMessage", errorMessage);
        model.addAttribute("experienceLevel", experienceLevel);

        try {
            if (code == null || code.isBlank()) {
                model.addAttribute("error", "Please enter Java code.");
                return "bug-detective";
            }

            BugReportDTO report = bugDetectiveService.analyzeCode(
                    code, errorMessage, experienceLevel
            );

            model.addAttribute("report", report);

        } catch (Exception e) {
            model.addAttribute("error",
                    "Unable to analyze code. Please try again.");
        }

        return "bug-detective";
    }
}