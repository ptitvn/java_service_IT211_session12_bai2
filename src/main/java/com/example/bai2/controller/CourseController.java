package com.example.bai2.controller;


import com.example.bai2.model.Course;
import com.example.bai2.service.CourseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private static final Logger logger = LoggerFactory.getLogger(CourseController.class);

    @Autowired
    private CourseService courseService;

    @GetMapping
    public List<Course> getAllCourses() {
        logger.info("Request GET /api/courses");
        return courseService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable Long id) {
        logger.info("Request GET /api/courses/{}", id);
        try {
            Course course = courseService.findById(id);
            if (course == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(course);
        } catch (RuntimeException e) {
            logger.error("Exception in getCourseById: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<Course> createCourse(@RequestBody Course course) {
        logger.info("Request POST /api/courses");
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(courseService.save(course));
        } catch (RuntimeException e) {
            logger.error("Exception in createCourse: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(@PathVariable Long id, @RequestBody Course course) {
        logger.info("Request PUT /api/courses/{}", id);
        try {
            return ResponseEntity.ok(courseService.update(id, course));
        } catch (RuntimeException e) {
            logger.error("Exception in updateCourse: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        logger.info("Request DELETE /api/courses/{}", id);
        try {
            courseService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            logger.error("Exception in deleteCourse: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}

