package com.example.teacher.controller;

import com.example.teacher.model.Teacher;
import com.example.teacher.repository.TeacherRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")   // Frontend (index.html) ke liye
@RestController
@RequestMapping("/teachers")
public class TeacherController {

    private final TeacherRepository repository;

    public TeacherController(TeacherRepository repository) {
        this.repository = repository;
    }

    // CREATE - POST /teachers
    @PostMapping
    public Teacher addTeacher(@RequestBody Teacher teacher) {
        return repository.save(teacher);
    }

    // READ - GET /teachers
    @GetMapping
    public List<Teacher> getAllTeachers() {
        return repository.findAll();
    }

    // UPDATE - PUT /teachers/{id}
    @PutMapping("/{id}")
    public Teacher updateTeacher(@PathVariable Long id,
                                 @RequestBody Teacher teacher) {

        Teacher existingTeacher = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        existingTeacher.setName(teacher.getName());
        existingTeacher.setSubject(teacher.getSubject());

        return repository.save(existingTeacher);
    }

    // DELETE - DELETE /teachers/{id}
    @DeleteMapping("/{id}")
    public String deleteTeacher(@PathVariable Long id) {
        repository.deleteById(id);
        return "Teacher deleted successfully";
    }
}
