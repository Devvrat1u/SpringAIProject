package com.springai.springaifirstproject.StreamingResponse;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    private final ChatClient chatClient;

    public CourseService(ChatClient chatClient){
        this.chatClient=chatClient;
    }

    public Course generateCourse(){
        return chatClient.prompt()
                .user(""" 
                        Suggests a java course
                        include the following details:
                        1. Course
                        2. Duration in hours
                        3. Difficulty level
                        Return the information in requested structure 
                        """)
                .call()
                .entity(Course.class); // this is called mapping, response ko hum Course ke obj/attributes se map kr rhe h
    }

}
