package com.example.demo.Contoller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Dto.SubtopicProgressResponseDto;
import com.example.demo.Service.taskCompletionService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Progress", description = "Subtopic completion & progress tracking")
@RestController
@RequestMapping("/api/subtopics/")
@SecurityRequirement(name = "bearerAuth")
public class taskCompletionContoller {
    
	private taskCompletionService taskCompletionService;

	public taskCompletionContoller(com.example.demo.Service.taskCompletionService taskCompletionService) {
		super();
		this.taskCompletionService = taskCompletionService;
	}
	
	@PostMapping("{subtopicId}/complete")
	public ResponseEntity<?> validateCompletion(@PathVariable String subtopicId) {
		try {
			
			String email = (String) SecurityContextHolder
	                .getContext()
	                .getAuthentication()
	                .getPrincipal();
            
			  SubtopicProgressResponseDto subtopicProgressResponse = taskCompletionService.completeTask(subtopicId, email);
			  
			
			return ResponseEntity.ok().body(subtopicProgressResponse);
			
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}
}
