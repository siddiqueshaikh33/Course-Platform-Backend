package com.example.demo.Dto;

import java.time.LocalDateTime;

public class CompletedSubtopicDTO {
	
	 private String subtopicId;
	    private String subtopicTitle;
	    private LocalDateTime completedAt;

	    public CompletedSubtopicDTO() {}

	    public CompletedSubtopicDTO(
	            String subtopicId,
	            String subtopicTitle,
	            LocalDateTime completedAt
	    ) {
	        this.subtopicId = subtopicId;
	        this.subtopicTitle = subtopicTitle;
	        this.completedAt = completedAt;
	    }

		public String getSubtopicId() {
			return subtopicId;
		}

		public void setSubtopicId(String subtopicId) {
			this.subtopicId = subtopicId;
		}

		public String getSubtopicTitle() {
			return subtopicTitle;
		}

		public void setSubtopicTitle(String subtopicTitle) {
			this.subtopicTitle = subtopicTitle;
		}

		public LocalDateTime getCompletedAt() {
			return completedAt;
		}

		public void setCompletedAt(LocalDateTime completedAt) {
			this.completedAt = completedAt;
		}

}
