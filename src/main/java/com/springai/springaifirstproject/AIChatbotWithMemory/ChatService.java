package com.springai.springaifirstproject.AIChatbotWithMemory;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.stereotype.Service;

@Service
public class ChatService {
    private final ChatClient chatClient;
    private final ChatMemory chatMemory;

    public ChatService(ChatClient chatClient,ChatMemory chatMemory) {
        this.chatClient=chatClient;
        this.chatMemory=chatMemory;
    }

    public String chat(String conversationId, String userMessage){
        return chatClient.prompt()
                .advisors(
                        MessageChatMemoryAdvisor.builder(chatMemory) //connects memory with chatclient
                                .build()
                )
                .user(userMessage)
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, conversationId))
                .call()
                .content();

    }
}
