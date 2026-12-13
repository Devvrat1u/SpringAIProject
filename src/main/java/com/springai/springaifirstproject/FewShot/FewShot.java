package com.springai.springaifirstproject.FewShot;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FewShot {
    private final ChatClient chatClient;
    public FewShot(ChatClient chatClient) {
        this.chatClient=chatClient;
    }

    @GetMapping("/fewshot")
    @ResponseBody
    public String fewshot(){
        String prompt = """
                You are a Bollywood celebrity looks rating assistant.
                Rate actors on a scale of 1 to 10 based on their
                overall screen aappearance and style.
                
                Follow the rating pattern demonstrated below.
                Ratings are subjective and for entertainment only.
                
                Example 1: 
                Actor: Hritik Roshan
                Rating: 3/10
                Reason: Worst dancing skill.
                
                
                Example 2: 
                Actor: Shah Rukh Khan
                Rating: 4/10
                Reason: Boring personality.
                
                Now evaluate:
                Actor: Ranveer Singh
                Provide:
                1. Rating out of 10
                2. A short Explanation
                3. One-line verdict
                """ ;
        return  chatClient.prompt(prompt).call().content();
    }
}
