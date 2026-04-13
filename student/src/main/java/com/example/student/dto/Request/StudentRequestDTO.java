package com.example.student.dto.Request;

public class StudentRequestDTO {

    private String name;
    private String email;
    private String course;

    // Default Constructor
    public StudentRequestDTO() {
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getCourse() {
        return course;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCourse(String course) {
        this.course = course;
    }
}