package com.example.studentcourse.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;

    // Many-to-Many relationship with Course
    // We use a Set to avoid duplicates
    // FetchType.LAZY is default for ManyToMany, but good to know
    // CascadeType.PERSIST/MERGE means if we save a student, we can save their
    // course association too
    @ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    @JoinTable(name = "student_course", // Name of the join table
            joinColumns = @JoinColumn(name = "student_id"), // FK for Student
            inverseJoinColumns = @JoinColumn(name = "course_id") // FK for Course
    )
    private Set<Course> courses = new HashSet<>();

    // Default Constructor (Required by Hibernate)
    public Student() {
    }

    // Constructor with fields
    public Student(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Set<Course> getCourses() {
        return courses;
    }

    public void setCourses(Set<Course> courses) {
        this.courses = courses;
    }

    // Helper method to add course easily
    public void addCourse(Course course) {
        this.courses.add(course);
        course.getStudents().add(this); // Mantain bidirectional consistency
    }
}
