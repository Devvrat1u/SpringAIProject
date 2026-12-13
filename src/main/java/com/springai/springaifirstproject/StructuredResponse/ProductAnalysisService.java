package com.springai.springaifirstproject.StructuredResponse;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.stereotype.Service;

@Service
public class ProductAnalysisService {
    private final ChatClient chatClient;
    private final BeanOutputConverter<ProductAnalysis> converter;

    public ProductAnalysisService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
        this.converter = new BeanOutputConverter<>(ProductAnalysis.class);

        System.out.println("\n ========== Format Instruction ==========");
        System.out.println(converter.getFormat());
        System.out.println("===========================\n");
    }

    public ProductAnalysis analyzeProduct(String description){
        String formatInstructions = converter.getFormat();
        System.out.println("Description = "+description);
        System.out.println("Format instructions = "+formatInstructions);
        String aiResponse = chatClient.prompt()
                .user(u -> u.text("""
                        You're an expert product analyst. Analyze the following product description
                        Product description:
                        {description}
                        
                        Identify:
                        1. Product category
                        2. Key feautures
                        3. Target audience
                        4.Pros
                        5. Cons
                        
                        Base your analysis on the provided description.
                        Do not invent specifications that are not provided.
                        If information is uncertain, clearly indicates that in the relevent fiels.
                        {format} 
                        """)
                        .param("description",description)
                        .param("format",formatInstructions))
                .call().content();

        System.out.println("====== RAW AI RESPONSE =========");
        System.out.println(aiResponse);
        ProductAnalysis analysis = converter.convert(aiResponse);
        System.out.println("===== CONVERTED JAVA OBJECT ======");
        System.out.println(analysis.getCategory());
        System.out.println(analysis.getFeatures());
        System.out.println(analysis.getTargetAudience());
        System.out.println(analysis.getPros());
        System.out.println(analysis.getCons());

        return analysis;

    }

}
