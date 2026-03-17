package com.txlegend;

//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@RestController

public class CourseController {
    @RequestMapping("api/v1/courses-offered")
    public Map<String, List<String>> getCourses(){

        List<String> foundationCourses = Arrays.asList( "Introduction to Programming", "Basic Computer Skills" );
        List<String> undergradCourses = Arrays.asList("Data Structures & Algorithms," ,
                "Operating Systems",
                "Object Oriented Programming",
                "Software Engineering",
                "Data Science");
        List<String> honoursCourses = Arrays.asList(
                "Advanced Data Structures & Algorithms",
                "AI & Machine Learning",
                "Advanced Software Engineering",
                "Cybersecurity Essentials"
        );

        Map<String, List<String>> courses = new HashMap<>();
        courses.put("Foundation Courses ", foundationCourses);
        courses.put("Undergraduate Courses ", undergradCourses);
        courses.put("Honours Courses ", honoursCourses);
        return courses;
    }
}