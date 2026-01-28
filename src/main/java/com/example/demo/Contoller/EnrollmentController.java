package com.example.demo.Contoller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Enrollment;
import com.example.demo.Service.EnrollmentService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;



@Tag(name = "Enrollment", description = "Course enrollment APIs")
@RestController
@RequestMapping("/api")
@SecurityRequirement(name = "bearerAuth")
public class EnrollmentController {
	
	private EnrollmentService enrollmentService;

	public EnrollmentController(EnrollmentService enrollmentService) {
		super();
		this.enrollmentService = enrollmentService;
	}
	
	
	@PostMapping("/courses/{courseId}/enroll")
	public ResponseEntity<?> getCourseEnrollment(@PathVariable String courseId) {
		try {
		String email = (String) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

		
		Enrollment enrollment = enrollmentService.getEnrollment(courseId, email);
		
		return ResponseEntity.ok(Map.of("enrollmentId", enrollment.getId(),"course Id", courseId, "courseTitle", enrollment.getCourse().getTitle(), "enrolledAt", enrollment.getEnrolledAt()));
		
		}catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", e.getMessage()));
		}
	}

}
