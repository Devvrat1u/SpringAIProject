package com.springai.springaifirstproject.FluxStreaming;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class StreamingService {
    private final ChatClient chatClient;

    public StreamingService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public Flux<String> streamChat(String query) {
        return chatClient.prompt()
                .system("you are a helpful assistant")
                .user(query)
                .stream()
                .content();

    }
}
