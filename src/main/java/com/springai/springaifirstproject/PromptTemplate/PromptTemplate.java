package com.springai.springaifirstproject.PromptTemplate;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class PromptTemplate {
    private final ChatClient chatClient;
    public PromptTemplate(ChatClient chatClient) {
        this.chatClient=chatClient;
    }

    @GetMapping("/promptTemplate")
    @ResponseBody
    public String prompt(@RequestParam String character,@RequestParam String movie ){
        String template = """ 
                Generate a negative review 
                for character {character} from {movie} in hindi
                """;

        return chatClient.prompt().
                user(u -> u.text(template)
                        .param("character",character)
                        .param("movie",movie)
                )
                .call()
                .content();
    }

    @GetMapping("/dynamic")
    @ResponseBody
    public String dynamic(@RequestParam String technology,@RequestParam String level,@RequestParam int count){
        String instruction;
        if(level.equalsIgnoreCase("Beginner")){
            instruction="Focus on basic concepts and simple examples";
        }
        else {
            instruction = "Focus on advanced concepts and real world scenarios";
        }
        String prompt = """
                Generate %d interview question for a %s developer.
                
                Experience Level: %s
                Instruction: %s
                """.formatted(count,technology,level,instruction);
        return chatClient
                .prompt(prompt)
                .call().content();

    }


}
