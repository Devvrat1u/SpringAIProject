package com.springai.springaifirstproject.StreamingResponse;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MultiCourseService {
    private final ChatClient chatClient;

    public MultiCourseService(ChatClient chatClient){
        this.chatClient=chatClient;
    }

    public List<Course> generateCourses(){
        return chatClient.prompt()
                .user(""" 
                        Suggests five java course
                        include the following details:
                        1. Course
                        2. Duration in hours
                        3. Difficulty level
                        Return the information as a list of courses. 
                        """)
                .call()
                .entity(new ParameterizedTypeReference<List<Course>>(){}); // this is called mapping, response ko hum Course ke obj/attributes se map kr rhe h
    }
}
