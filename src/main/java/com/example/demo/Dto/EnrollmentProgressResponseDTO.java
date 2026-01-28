package com.example.demo.Dto;

import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class EnrollmentProgressResponseDTO {
  
	 private int enrollmentId;
	    private String courseId;
	    private String courseTitle;

	    private int totalSubtopics;
	    private int completedSubtopics;
	    private double completionPercentage;

	    private List<CompletedSubtopicDTO> completedItems;

	    public EnrollmentProgressResponseDTO() {}

	    public EnrollmentProgressResponseDTO(
	            int enrollmentId,
	            String courseId,
	            String courseTitle,
	            int totalSubtopics,
	            int completedSubtopics,
	            double completionPercentage,
	            List<CompletedSubtopicDTO> completedItems
	    ) {
	        this.enrollmentId = enrollmentId;
	        this.courseId = courseId;
	        this.courseTitle = courseTitle;
	        this.totalSubtopics = totalSubtopics;
	        this.completedSubtopics = completedSubtopics;
	        this.completionPercentage = completionPercentage;
	        this.completedItems = completedItems;
	    }

		public int getEnrollmentId() {
			return enrollmentId;
		}

		public void setEnrollmentId(int enrollmentId) {
			this.enrollmentId = enrollmentId;
		}

		public String getCourseId() {
			return courseId;
		}

		public void setCourseId(String courseId) {
			this.courseId = courseId;
		}

		public String getCourseTitle() {
			return courseTitle;
		}

		public void setCourseTitle(String courseTitle) {
			this.courseTitle = courseTitle;
		}

		public int getTotalSubtopics() {
			return totalSubtopics;
		}

		public void setTotalSubtopics(int totalSubtopics) {
			this.totalSubtopics = totalSubtopics;
		}

		public int getCompletedSubtopics() {
			return completedSubtopics;
		}

		public void setCompletedSubtopics(int completedSubtopics) {
			this.completedSubtopics = completedSubtopics;
		}

		public double getCompletionPercentage() {
			return completionPercentage;
		}

		public void setCompletionPercentage(double completionPercentage) {
			this.completionPercentage = completionPercentage;
		}

		public List<CompletedSubtopicDTO> getCompletedItems() {
			return completedItems;
		}

		public void setCompletedItems(List<CompletedSubtopicDTO> completedItems) {
			this.completedItems = completedItems;
		}    
}
