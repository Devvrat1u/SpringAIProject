package com.springai.springaifirstproject.StructuredResponse;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class CodeReviewController {
    private final CodeReviewService codeReviewService;

    public CodeReviewController(CodeReviewService codeReviewService){
        this.codeReviewService=codeReviewService;
    }

    @GetMapping("/codeReview")
    public String getCodeReview(){
        return "StructuredResponse/submitcode";
    }

    @PostMapping("/reviewCode")
    public String reviewCode(@RequestParam("code") String code, Model model){
        model.addAttribute("code",code);

        if(code == null || code.isBlank()){
            model.addAttribute("error","Please enter valid java code review");
            return "StructuredResponse/submitcode";
        }

        try {
            List<String> suggestions = codeReviewService.codeReview(code);
            model.addAttribute("suggestions",suggestions);
        }catch (Exception e){
            e.printStackTrace();
            model.addAttribute("error","Unable to review your code");
        }
        return "StructuredResponse/submitcode";
    }
}
