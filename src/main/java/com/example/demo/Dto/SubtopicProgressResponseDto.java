package com.example.demo.Dto;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

@Component
public class SubtopicProgressResponseDto {
	private String subtopicId;
	
	private boolean completed;
	
	private LocalDateTime completedAt;

	public SubtopicProgressResponseDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public SubtopicProgressResponseDto(String subtopicId, boolean completed, LocalDateTime completedAt) {
		super();
		this.subtopicId = subtopicId;
		this.completed = completed;
		this.completedAt = completedAt;
	}

	public String getSubtopicId() {
		return subtopicId;
	}

	public void setSubtopicId(String subtopicId) {
		this.subtopicId = subtopicId;
	}

	public boolean isCompleted() {
		return completed;
	}

	public void setCompleted(boolean completed) {
		this.completed = completed;
	}

	public LocalDateTime getCompletedAt() {
		return completedAt;
	}

	public void setCompletedAt(LocalDateTime completedAt) {
		this.completedAt = completedAt;
	}
}
