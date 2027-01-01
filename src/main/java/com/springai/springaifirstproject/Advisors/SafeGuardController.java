package com.springai.springaifirstproject.Advisors;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
public class SafeGuardController {
    private final VectorStore vectorStore;
    private final ChatClient chatClient;

    public SafeGuardController(VectorStore vectorStore, ChatClient.Builder chatClientBuilder) {
        this.vectorStore = vectorStore;
        List<String> restrictedWords = List.of(
                "hacking",
                "phishing",
                "malware",
                "hacking",
                "spyware",
                "exploit",
                "password thef",
                "teach me how to rob"
        );

        SafeGuardAdvisor safeGuardAdvisor =
                SafeGuardAdvisor.builder()
                        .sensitiveWords(restrictedWords).failureResponse(
                                "Your request contains restricted content." + " Please ask an appropriate question."
                        )
                        .build();

        this.chatClient = chatClientBuilder
                .defaultAdvisors(safeGuardAdvisor)
                .build();
    }


    @GetMapping(value = "/ask")
    public String askQuestions(@RequestParam String question){
        List<Document> documents = vectorStore.similaritySearch(
                SearchRequest.builder()
                        .query(question)
                        .topK(4)
                        .build()
        );

        String context = documents.stream()
                .map(Document::getText)
                .collect(Collectors.joining("\n\n"));

        String answer = chatClient.prompt()
                .user("""
                        Answer the question using ONLY the following context.
                        
                        If the answer is not available, say "I don't have enough information in the provided document."
                        
                        Context: 
                        %s
                        
                        Question:
                        %s
                        """.formatted(context,question))
                .call()
                .content();
        return answer;
    }

}

