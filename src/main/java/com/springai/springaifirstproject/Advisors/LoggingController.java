package com.springai.springaifirstproject.Advisors;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoggingController {
    private final ChatClient chatClient;

    public  LoggingController(ChatClient.Builder builder){
        this.chatClient = builder.defaultAdvisors(
                new SimpleLoggerAdvisor()
        ).build();
    }

    @PostMapping("/simple")
    public String simple(@RequestParam String question){
        return chatClient.prompt().user(question).call().content();
    }

}
