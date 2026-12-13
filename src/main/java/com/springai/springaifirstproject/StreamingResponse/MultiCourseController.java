package com.springai.springaifirstproject.StreamingResponse;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class MultiCourseController {

    private final MultiCourseService multiCourseService;

    public MultiCourseController(MultiCourseService multiCourseService){
        this.multiCourseService=multiCourseService;
    }

    @GetMapping("/showMultiCourse")
    public String getMultiCourse(){
        return "StreamingResponse/courses";
    }

    @GetMapping("/multi-course-details")
    public String getMultiCourseDetails(Model model){
        List<Course> course = multiCourseService.generateCourses();

        model.addAttribute("course",course);
        return "StreamingResponse/courses";
    }
}
