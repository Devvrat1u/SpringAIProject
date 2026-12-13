package com.springai.springaifirstproject.StructuredResponse;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductAnalysisService service;

    public ProductController(ProductAnalysisService service) {
        this.service = service;
    }

    @PostMapping("/analyze")
    public ProductAnalysis analyzeProduct(@RequestBody ProductRequest request){

        System.out.println("Received request: "+ request);

        if(request == null || request.description() == null){
            throw new IllegalArgumentException("Request body must contain decription field");
        }

        return service.analyzeProduct(request.description());
    }

    public record ProductRequest(String description){
        
    }
}
