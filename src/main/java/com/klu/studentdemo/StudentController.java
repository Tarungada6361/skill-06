package com.klu.studentdemo;

import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
public class StudentController {

    private final StudentRepository repository;

    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/student/{id}")
    public Student getStudent(@PathVariable int id) {

        if(id <= 0){
            throw new InvalidInputException("Invalid student ID format");
        }

        Optional<Student> student = repository.findById(id);

        if(student.isEmpty()){
            throw new StudentNotFoundException("Student not found with id " + id);
        }

        return student.get();
    }

    @PostMapping("/student")
    public Student addStudent(@RequestBody Student student){
        return repository.save(student);
    }
}