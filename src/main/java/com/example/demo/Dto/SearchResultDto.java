package com.example.demo.Dto;

import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class SearchResultDto {
   private String result;
   
   private List<CourseResultDto> courseResultDtos;

   
   public SearchResultDto() {
	super();
	// TODO Auto-generated constructor stub
}

   public SearchResultDto(String result, List<CourseResultDto> courseResultDtos) {
	super();
	this.result = result;
	this.courseResultDtos = courseResultDtos;
}

   public String getResult() {
	return result;
   }

   public void setResult(String result) {
	this.result = result;
   }

   public List<CourseResultDto> getCourseResultDtos() {
	return courseResultDtos;
   }

   public void setCourseResultDtos(List<CourseResultDto> courseResultDtos) {
	this.courseResultDtos = courseResultDtos;
   }
   
}
