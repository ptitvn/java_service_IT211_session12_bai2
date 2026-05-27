package com.example.bai2.service;


import com.example.bai2.model.Course;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {
    private static final Logger logger = LoggerFactory.getLogger(CourseService.class);

    private List<Course> courses = new ArrayList<>();
    private Long nextId = 1L;

    public List<Course> findAll() {
        return courses;
    }

    public Course findById(Long id) {
        return courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElseGet(() -> {
                    logger.warn("Course not found with id {}", id);
                    return null;
                });
    }

    public Course save(Course course) {
        course.setId(nextId++);
        courses.add(course);
        logger.info("Created new course: {}", course.getCourseName());
        return course;
    }

    public Course update(Long id, Course newCourse) {
        Course course = findById(id);
        if (course == null) {
            logger.warn("Cannot update. Course not found with id {}", id);
            throw new RuntimeException("Course not found");
        }
        course.setCourseName(newCourse.getCourseName());
        course.setInstructor(newCourse.getInstructor());
        course.setDurationHours(newCourse.getDurationHours());
        course.setFee(newCourse.getFee());
        logger.info("Updated course with id {}", id);
        return course;
    }

    public void delete(Long id) {
        Course course = findById(id);
        if (course == null) {
            logger.warn("Cannot delete. Course not found with id {}", id);
            throw new RuntimeException("Course not found");
        }
        courses.remove(course);
    }
}
