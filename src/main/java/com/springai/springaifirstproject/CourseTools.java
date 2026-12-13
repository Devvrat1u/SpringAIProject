package com.springai.springaifirstproject;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
public class CourseTools {

    @Tool(description = "Get details about a course offered by Xansa ")
    public String getCourseDetails(String courseName){
        if(courseName.equalsIgnoreCase("Spring AI")){
            return "Course duration 90hr";
        }
        if(courseName.equalsIgnoreCase("Java")){
            return "Course duration 60hr";
        }
        if(courseName.equalsIgnoreCase("Python")){
            return "Course duration 30hr";
        }
        return "Course not found";
    }
}
