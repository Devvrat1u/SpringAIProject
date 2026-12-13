package com.springai.springaifirstproject.StructuredResponse;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.converter.MapOutputConverter;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class DocumentAnalyzerService {
    private final ChatClient chatClient;
    public DocumentAnalyzerService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public Map<String,Object> analyze(String documentType,String text){

        return chatClient.prompt()
                .system("""
                        You are an intelligent document analyzer.
                        Analyze the provided document and extract
                        the relevant information. The output field should depends on the
                        type of document being analyzed.
                        Do not invent information that is not present in the document.
                        Return the result as structured data. 
                        """)
                .user(u -> u.text("""
                        Analyze this {documentType}.
                        Document:
                        {text}
                        Extract all relevant information.
                        """)
                        .param("documentType",documentType)
                        .param("text",text))
                .call()
                .entity(new MapOutputConverter());

    }

    public Map<String,Object> analyzeUI(String documentType,String text){

        Map<String, Object> result = chatClient.prompt()
                .system("""
                        You are an intelligent document analyzer.
                        Analyze the provided document and extract
                        the relevant information. The output field should depends on the
                        type of document being analyzed.
                        Do not invent information that is not present in the document.
                        Return the result as structured data. 
                        """)
                .user(u -> u.text("""
                        Analyze this {documentType}.
                        Document:
                        {text}
                        Extract all relevant information.
                        """)
                        .param("documentType",documentType)
                        .param("text",text))
                .call()
                .entity(new MapOutputConverter());
        System.out.println("\n============ AI Extracted Data========= ");

        for(Map.Entry<String, Object> entry : result.entrySet()){
            System.out.println("Key :"+ entry.getKey());
            System.out.println("Value :"+ entry.getValue());
            System.out.println("--------------------------");
        }
        return result;
    }
}
