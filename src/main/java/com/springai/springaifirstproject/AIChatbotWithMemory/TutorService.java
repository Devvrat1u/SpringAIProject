package com.springai.springaifirstproject.AIChatbotWithMemory;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.stereotype.Service;

@Service
public class TutorService {

    private final ChatClient chatClient;
    private final ChatMemory chatMemory;

    public TutorService(ChatClient chatClient, ChatMemory chatMemory) {
        this.chatClient = chatClient;
        this.chatMemory = chatMemory;
    }

    public String ask(String conversationId, String topic, String question) {
        return chatClient.prompt()
                .system("You are a concise tutor for " + topic + ". Keep answers under 6 lines.")
                .advisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .user(question)
                .advisors(
                        a -> a.param(ChatMemory.CONVERSATION_ID, conversationId)
                )
                .call()
                .content();
    }

    public void clear(String conversationId) {
        chatMemory.clear(conversationId);
    }
}
