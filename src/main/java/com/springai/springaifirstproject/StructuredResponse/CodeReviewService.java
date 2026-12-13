package com.springai.springaifirstproject.StructuredResponse;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.converter.ListOutputConverter;
import org.springframework.core.convert.support.DefaultConversionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CodeReviewService {
    private final ChatClient chatClient;
    private final ListOutputConverter converter;

    public CodeReviewService(ChatClient.Builder chatClientBuilder){
        this.chatClient=chatClientBuilder.build();
        this.converter=new ListOutputConverter(new DefaultConversionService());
    }

    public List<String> codeReview(String code){
        String formatInstructions=converter.getFormat();
        String aiResponse = chatClient.prompt()
                .user(u -> u.text("""
                        You are an experienced multi language code reviewer.
                        Chaeck the syntax provided by the user and identify the language.
                        
                        Identify the most improtant improvements 
                        related to:
                        
                        1. Code quality
                        2. Naming Conventions
                        3. Exception Handling
                        4. Performance
                        5. Readability
                        6. Best practices
                        
                        Program source code:
                        {code}
                        
                        Instructions:
                        - Provide a maximum of 8 suggestions.
                        - Each suggestion must be short actionable sentance.
                        - Do not repeat suggestions.
                        - Do not rewrite entire program.
                        - Do not invent problems that are not present
                        - If the code is good mention useful improvements
                          only where applicable.
                        - Do not include numbering.
                        - Do not use commas inside individual suggestions.
                        - Return only the list of suggestions.
                        
                        Follow these output format instructions:
                        {format} 
                        """)
                        .param("code",code)
                        .param("format",formatInstructions)
                )
                .call()
                .content();
        return converter.convert(aiResponse);
    }
}
