package com.springai.springaifirstproject;

import org.springframework.ui.Model;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/ai")
public class AIController {

    private final ChatClient chatClient;
    public AIController(ChatClient.Builder builder){
        this.chatClient=builder.build();
    }

    @GetMapping
    public String ask()
    {
        return "index";
    }

    @PostMapping("/ask")
    public String askResult(@RequestParam String question,Model model) {
        String response = chatClient
                .prompt(question)
                .call()
                .content();
        model.addAttribute("response",response);
        return "index";
    }

}
