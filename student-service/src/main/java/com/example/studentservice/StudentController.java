package com.example.studentservice;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    private static List<Student> students = new ArrayList<>(
        Arrays.asList(
            new Student(1, "Harsha"),
            new Student(2, "Karan"),
            new Student(3, "Imran")
        )
    );

    @GetMapping
    public List<Student> getAllStudents() {
        return students;
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {
        return students.stream().filter(s -> s.getId() == id).findFirst().orElse(null);
    }
}
