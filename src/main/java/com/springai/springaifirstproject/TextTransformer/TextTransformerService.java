package com.springai.springaifirstproject.TextTransformer;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class TextTransformerService {

    private final ChatClient chatClient;

    public TextTransformerService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String transform(String text, String operation) {

        return chatClient.prompt()
                .system("You are an expert text transformation assistant. "
                        + "Perform the requested operation accurately.")
                .user("Operation: " + operation + "\nText: " + text)
                .call()
                .content();
    }
}
