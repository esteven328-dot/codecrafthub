package com.example.codecrafthub.service;

import com.example.codecrafthub.exception.CourseNotFoundException;
import com.example.codecrafthub.model.Course;
import com.example.codecrafthub.model.CourseStatus;
import com.example.codecrafthub.repository.CourseFileRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    private final CourseFileRepository repository;

    public CourseService(CourseFileRepository repository) {
        this.repository = repository;
    }

    public List<Course> getAllCourses() {
        return repository.findAll();
    }

    public Course getCourseById(Long id) {
        return repository.findAll()
                .stream()
                .filter(course -> course.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new CourseNotFoundException(id));
    }

    public Course createCourse(Course course) {
        List<Course> courses = repository.findAll();
        long nextId = courses.stream()
                .mapToLong(Course::getId)
                .max()
                .orElse(0) + 1;
        course.setId(nextId);
        if (course.getStatus() == null) {
            course.setStatus(CourseStatus.NOT_STARTED);
        }
        courses.add(course);
        repository.saveAll(courses);
        return course;
    }

    public Course updateCourse(Long id, Course updatedCourse) {
        List<Course> courses = repository.findAll();
        Course existingCourse = courses.stream()
                .filter(course -> course.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new CourseNotFoundException(id));
        updatedCourse.setId(id);
        if (updatedCourse.getStatus() == null) {
            updatedCourse.setStatus(existingCourse.getStatus());
        }
        courses.remove(existingCourse);
        courses.add(updatedCourse);
        repository.saveAll(courses);
        return updatedCourse;
    }

    public Course updateStatus(Long id, CourseStatus status) {
        List<Course> courses = repository.findAll();
        Course course = courses.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new CourseNotFoundException(id));
        course.setStatus(status);
        repository.saveAll(courses);
        return course;
    }

    public void deleteCourse(Long id) {
        List<Course> courses = repository.findAll();
        boolean removed = courses.removeIf(course -> course.getId().equals(id));
        if (!removed) {
            throw new CourseNotFoundException(id);
        }
        repository.saveAll(courses);
    }
}
