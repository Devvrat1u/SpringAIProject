package com.springai.springaifirstproject;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.metadata.Usage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class MaxController {
    private final ChatClient chatClient;

    public MaxController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/max-token")
    @ResponseBody
    public String maxToken(){
        ChatResponse response = chatClient.prompt()
                .user("Explain what spring boot in 10 words")
                .options(GoogleGenAiChatOptions.builder().maxOutputTokens(20))
                .call()
                .chatResponse();

        String text = response.getResult().getOutput().getText();
        String finishReason = response.getResult().getMetadata().getFinishReason();
        String model = response.getMetadata().getModel();
        Usage usage = response.getMetadata().getUsage();
        Integer inputTokens = usage.getPromptTokens();
        Integer outputTokens = usage.getCompletionTokens();
        Integer totalTokens = usage.getTotalTokens();
        return "<pre>" +
                "Answer: " + text + "\n\n" +
                "Finish reason: " + finishReason + "\n" +
                "Model: " + model + "\n" +
                "Input token: " + inputTokens + "\n" +
                "Output token: " + outputTokens + "\n" +
                "Total token: " + totalTokens + "\n" +
                "<pre>";
    }

    @GetMapping("/prompting")
    @ResponseBody
    public String getPrompting(){
        String response = chatClient.prompt()
                .system("You're an Indian Mom. Explain concepts in easy language")
                .user("Pizza maggie ghar ke khaane se aache hai.Expalin in hindi")
                .call().content();
        return "<pre>" + response +
                "<pre>";
    }
}
