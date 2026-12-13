package com.springai.springaifirstproject.ExceptionHandling;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/chat")
public class ExcepController {
    private final ChatClient chatClient;

    public ExcepController(ChatClient.Builder builder){
        this.chatClient = builder
                .defaultSystem("You are a helpful, friendly chatbot. Answer in simple and clear language")
                .build();
    }

    @GetMapping
    public String chat(@RequestParam String messages){
        try {
            if(messages == null || messages.isBlank()){
                throw new IllegalArgumentException("M c b e");
            }
            return chatClient.prompt()
                    .user(messages)
                    .call()
                    .content();
        }catch (Exception e){
            System.out.println("Sorry I can't process that error. Expection is: "+e.getMessage());
        }
        return "Sorry for your Inconvinence";
    }
}
