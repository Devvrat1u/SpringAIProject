package com.springai.springaifirstproject.ExceptionHandling;

import com.google.genai.errors.ClientException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public String handleRuntime(RuntimeException ex,Model model){
        Throwable cause = ex.getCause();
        if(cause instanceof ClientException ce){
            String msg = String.valueOf(ce.getMessage());
            if(msg.contains("API key not valid") || msg.contains("401")){
                model.addAttribute("error","Invalid API Key");
            } else if (msg.contains("402")) {
                model.addAttribute("error","Invalid Key");
            } else if (msg.contains("404")) {
                model.addAttribute("error","Invalid Model Name");
            } else if (msg.contains("429")) {
                model.addAttribute("error","Rate limit error");
            }else {
                model.addAttribute("error","AI Service error");
            }
        }
        return "error";
    }

    /**
    @ExceptionHandler(Exception.class)
    public String handlerException(Exception ex, Model model){
        model.addAttribute("error","Something went wrong please try again later");
        return "error";
    }
    */
}
