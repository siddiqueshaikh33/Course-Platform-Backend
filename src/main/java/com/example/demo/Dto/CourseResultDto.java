package com.example.demo.Dto;

import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class CourseResultDto {
    private String courseId;
    
    private String courseTitle;
    
    private List<MatchResultDto> matchResultDtos;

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

	public List<MatchResultDto> getMatchResultDtos() {
		return matchResultDtos;
	}

	public void setMatchResultDtos(List<MatchResultDto> matchResultDtos) {
		this.matchResultDtos = matchResultDtos;
	}
    
    
}
