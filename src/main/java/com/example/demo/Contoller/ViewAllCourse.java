package com.example.demo.Contoller;



import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.Service.CourseService;

import io.swagger.v3.oas.annotations.tags.Tag;


@Tag(name = "Courses", description = "Public course browsing APIs")
@RestController
@RequestMapping("/api/courses")
public class ViewAllCourse {

    private final CourseService courseService;

    public ViewAllCourse(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<?> getAllCourses() {
        return ResponseEntity.ok(courseService.fetchAllCourse());
    }

    // 🔹 Single course
    @GetMapping("/{courseId}")
    public ResponseEntity<?> getCourseById(
            @PathVariable String courseId) {
        return ResponseEntity.ok(courseService.fetchById(courseId));
    }

}
