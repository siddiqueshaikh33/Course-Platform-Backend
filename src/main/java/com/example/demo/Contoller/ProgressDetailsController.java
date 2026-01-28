package com.example.demo.Contoller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Dto.EnrollmentProgressResponseDTO;
import com.example.demo.Service.ProgressDetailsService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Progress", description = "Subtopic completion & progress tracking")
@RestController
@RequestMapping("/api/enrollments/")
@SecurityRequirement(name = "bearerAuth")
public class ProgressDetailsController {
	
	private ProgressDetailsService progressDetailsService;
	
	public ProgressDetailsController(ProgressDetailsService progressDetailsService) {
		super();
		this.progressDetailsService = progressDetailsService;
	}

	@GetMapping("{enrollmentId}/progress")
	public ResponseEntity<?> getProcessDetails(@PathVariable int enrollmentId) {
		try {
			
			String email = (String) SecurityContextHolder
	                .getContext()
	                .getAuthentication()
	                .getPrincipal();
			
		EnrollmentProgressResponseDTO enrollmentProgressResponseDTO =	progressDetailsService.getProgressData(email, enrollmentId);
		return ResponseEntity.ok().body(enrollmentProgressResponseDTO);
			
			
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}
}
