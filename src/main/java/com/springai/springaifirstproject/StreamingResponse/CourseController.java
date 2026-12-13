package com.springai.springaifirstproject.StreamingResponse;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService){
        this.courseService=courseService;
    }

    @GetMapping("/showCourse")
    public Course getCourse(){
        return courseService.generateCourse();
    }

    @GetMapping("/course-details")
    public String getCourseDetails(){
        Course course = courseService.generateCourse();
        return "Course: " + course.getCourseName() +
                "\nDuration: " + course.getDurationHours() + 
                "\nLevel: " + course.getLevel();
    }

//    @PostMapping("/generateCourse")
//    public String generateCourse(){
//
//    }
}
