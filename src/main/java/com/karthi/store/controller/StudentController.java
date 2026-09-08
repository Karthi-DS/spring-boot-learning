package com.karthi.store.controller;


import com.karthi.store.data.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    public List<Student> students = new ArrayList<>(List.of(
            new Student(1, 60,"karthi"),
            new Student(2, 80,"rahul")
    ));

    @GetMapping
    public List<Student> getStudents(){
        return students;
    }

    @PostMapping
    public String addStudent(@RequestBody Student data){
        students.add(data);
        return "Student added Successfully";
    }
}
