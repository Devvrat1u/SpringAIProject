package com.springai.springaifirstproject;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/user")
public class AIAssistantController {
    private final AIService aiService;

    public AIAssistantController(AIService aiService){
        this.aiService=aiService;
    }

    @GetMapping("/assistant")
    public String showAssistant(){
        return "assistant";
    }

    @PostMapping("/generate")
    public String postAssistant(@RequestParam String role, @RequestParam String question,@RequestParam Double temp ,Model model){
        model.addAttribute("role",role);
        model.addAttribute("question",question);


        try {
            String response = "";

            response = aiService.generateWithRoleAndTemperature(question,role,temp);

            model.addAttribute("response",response);
        }catch (Exception e){
            model.addAttribute("error","Unable to generate response");
        }
        return "assistant";
    }
    private ChatClient chatClient;
    @GetMapping("/max-token")
    @ResponseBody
    public String maxToken(){
        String answer = chatClient.prompt()
                .user("Explain what spring boot is")
                .options(GoogleGenAiChatOptions.builder()
                        .maxOutputTokens(50))
                .call()
                .content();
        return answer;
    }
}
