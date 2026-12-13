package com.springai.springaifirstproject.TopP_NucleusSampling;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sampling")
public class SamplingController {

    private final ChatClient chatClient;

    public SamplingController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @PostMapping("/generate")
    public String generate(
            @RequestParam String question,
            @RequestParam Integer topK,
            @RequestParam Double topP) {

        return chatClient.prompt()
                .user(question)
                .options(
                        GoogleGenAiChatOptions.builder()
                                .topK(topK)
                                .topP(topP)
                )
                .call()
                .content();
    }
}
