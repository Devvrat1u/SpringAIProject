package com.springai.springaifirstproject;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class InterviewService {
    private final ChatClient chatClient;

    public InterviewService(ChatClient.Builder builder){
        this.chatClient = builder.build();
    }
    public String generateQuestions(String technology, String difficulty){
        return chatClient.prompt()
                .user(userSpec -> userSpec
                        .text(""" 
                                Generate 5 interview questions
                                for the following technology: {technology}.
                                Difficulty level: {difficulty}.
                                Number the questions 1 to 5.
                                Keep the question appropriate for the specific difficulty.
                                """)
                        .param("technology",technology)
                        .param("difficulty",difficulty)
                )
                .call()
                .content();
    }
}
