package com.springai.springaifirstproject;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/temperature")
public class AITemperatureController {
    public final AIService aiService;
    public AITemperatureController(AIService aiService){
        this.aiService = aiService;
    }

    @GetMapping("/home")
    public String showHome(){
        return "temperature";
    }

    @PostMapping("/generate")
    public String generate(@RequestParam String prompt, @RequestParam String mode, Model model){
        model.addAttribute("prompt",prompt);
        model.addAttribute("mode",mode);

        try {
            String response;
            if("override".equals(mode)){
                response = aiService.generateWithLowTemperature(prompt);
                model.addAttribute("temperature",0.1);
            }
            else {
                response = aiService.generateWithDefault(prompt);
                model.addAttribute("temperature",0.9);
            }
            model.addAttribute("response",response);
        }catch (Exception e){
            model.addAttribute("error","Unable to generate response");
        }
        return "temperature";
    }


}
