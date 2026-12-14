package com.springai.springaifirstproject.SentimentAnalyzer;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class SentimentService {

    private final ChatClient chatClient;

    public SentimentService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public SentimentResponse analyze(String feedback) {

        return chatClient.prompt()
                .system("""
                    You are a sentiment analysis assistant.
                    Analyze the user's feedback.

                    Return:
                    1. sentiment: POSITIVE, NEGATIVE, or NEUTRAL
                    2. explanation: A short explanation.

                    Do not use any other sentiment category.
                    """)
                .user(feedback)
                .call()
                .entity(SentimentResponse.class);
    }
}
