package com.springai.springaifirstproject.interviewPreprationAsisstant;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/interview")
public class PrepController {

    private final PrepService prepService;

    public PrepController(PrepService prepService){
        this.prepService = prepService;
    }

    @GetMapping("/prep")
    public String getPrepInterview(){
        return "/interviewPreprationAssistant/prepInterview";
    }

    @PostMapping("/generate")
    public String postPrepInterview(@RequestParam String instruction,@RequestParam String difficulty,@RequestParam String subject, Model model){
        String response = "";
        try {
            response = prepService.generateInterviewQuestions(instruction,difficulty,subject);

            model.addAttribute("subject", subject);
            model.addAttribute("difficulty", difficulty);
            model.addAttribute("instruction", instruction);
            model.addAttribute("generatedQuestion", response);
        }catch (Exception e){
            model.addAttribute("error","Unable to generate the answer");
        }

        return "/interviewPreprationAssistant/prepInterview";
    }

    @GetMapping("/showEvaluate")
    public String showEvaluate(
            @RequestParam String question,
            @RequestParam String subject,
            Model model) {

        model.addAttribute("question", question);
        model.addAttribute("subject", subject);

        return "interviewPreprationAssistant/evaluate";
    }

    @PostMapping("/evaluate")
    public String evaluate(@RequestParam String question,@RequestParam String subject,@RequestParam String answer,Model model){

        try {
            AnswerEvaluationDTO answerEvaluationDTO = prepService.evaluateAnswer(question,subject,answer);
            model.addAttribute("evaluation",answerEvaluationDTO);
            model.addAttribute("subject", subject);
            model.addAttribute("question", question);
            model.addAttribute("answer", answer);
        }catch (Exception e){
            model.addAttribute("error","Unable to generate answer");
        }

        return "/interviewPreprationAssistant/evaluate";
    }
}
