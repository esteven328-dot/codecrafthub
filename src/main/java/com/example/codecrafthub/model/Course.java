package com.example.codecrafthub.model;

import java.time.LocalDate;

public class Course {
    private Long id;
    private String courseName;
    private String description;
    private LocalDate targetCompletionDate;
    private CourseStatus status;

    public Course() {
    }

    public Course(
            Long id,
            String courseName,
            String description,
            LocalDate targetCompletionDate,
            CourseStatus status) {
        this.id = id;
        this.courseName = courseName;
        this.description = description;
        this.targetCompletionDate = targetCompletionDate;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getTargetCompletionDate() {
        return targetCompletionDate;
    }

    public void setTargetCompletionDate(LocalDate targetCompletionDate) {
        this.targetCompletionDate = targetCompletionDate;
    }

    public CourseStatus getStatus() {
        return status;
    }

    public void setStatus(CourseStatus status) {
        this.status = status;
    }
}
