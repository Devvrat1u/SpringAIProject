package com.springai.springaifirstproject.StructuredResponse;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Controller
@RequestMapping("/api")
public class DocumentController {
    private final DocumentAnalyzerService service;

    public DocumentController(DocumentAnalyzerService service) {
        this.service = service;
    }

    @PostMapping("/analyze")
    @ResponseBody
    public Map<String,Object> analyze(@RequestBody DocumentRequest request){
        return service.analyze(request.documentType(),request.text());
    }
    @PostMapping("/analyzeUI")
    @ResponseBody
    public Map<String,Object> analyzeUI(@RequestBody DocumentRequest request){
        return service.analyzeUI(request.documentType(),request.text());
    }

    @GetMapping("/document")
    public String document() {
        return "StructuredResponse/document";
    }


}
