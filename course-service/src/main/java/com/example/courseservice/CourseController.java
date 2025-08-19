package com.example.courseservice;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private static List<Course> courses = new ArrayList<>(
        Arrays.asList(
            new Course(1, "AWS"),
            new Course(2, "AZURE"),
            new Course(3, "DevOps")
        )
    );

    @GetMapping
    public List<Course> getAllCourses() {
        return courses;
    }

    @GetMapping("/{id}")
    public Course getCourseById(@PathVariable int id) {
        return courses.stream().filter(c -> c.getId() == id).findFirst().orElse(null);
    }
}
