package com.springai.springaifirstproject;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class InterviewController {
    private final InterviewService interviewService;

    public InterviewController(InterviewService interviewService){
        this.interviewService = interviewService;
    }

    @GetMapping("/interviewQuestion")
    public String getInterviewForm(){
        return "interview";
    }

    @PostMapping("/generate")
    public String generateQuestions(@RequestParam String technology,@RequestParam String difficulty, Model model){

        if(technology.isBlank() || difficulty.isBlank()){
            model.addAttribute("error","Please fill the fields");
        }

        try{
            String result = interviewService.generateQuestions(technology,difficulty);
            model.addAttribute("questions",result);
            model.addAttribute("technology",technology);
            model.addAttribute("difficulty",difficulty);
        }catch (Exception e){
            model.addAttribute("error","Unable to generate questions, please try again later");
        }

        return "interview";
    }

}
