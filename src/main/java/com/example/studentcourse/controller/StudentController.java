package com.example.studentcourse.controller;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.entity.Student;
import com.example.studentcourse.repository.CourseRepository;
import com.example.studentcourse.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/students")
// @CrossOrigin needed if frontend runs on different port (e.g. VS Code Live
// Server),
// but since we will serve HTML from simple file or same port, it might be okay.
// Adding it for safety if user opens HTML file directly.
@CrossOrigin(origins = "*")
public class StudentController {

    // Injecting Repositories DIRECTLY (No Service Layer as per strict rules)
    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    // 1. Get all students
    @GetMapping
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // 2. Add a new student
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentRepository.save(student);
    }

    // 3. Delete a student
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        studentRepository.deleteById(id);
    }

    // 4. Assign a course to a student
    @PostMapping("/{studentId}/courses/{courseId}")
    public Student assignCourseToStudent(@PathVariable Long studentId, @PathVariable Long courseId) {
        // Find Student
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));

        // Find Course
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found"));

        // Add course to student
        // This helper method also updates the other side of relationship for
        // consistency
        student.addCourse(course);

        // Save Student (Cascade will handle saving the relationship in Join Table)
        return studentRepository.save(student);
    }
}
