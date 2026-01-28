package com.example.demo.Dto;

import org.springframework.stereotype.Component;

@Component
public class GetCourseDto {
	
	private String id;
	
	private String title;
	
	private String description;
	
	private Long topicCount;
	
	private Long subtopicCount;
	
	
	public GetCourseDto() {
		super();
		// TODO Auto-generated constructor stub
	}




	public GetCourseDto(String id, String title, String description, Long topicCount, Long subtopicCount) {
		super();
		this.id = id;
		this.title = title;
		this.description = description;
		this.topicCount = topicCount;
		this.subtopicCount = subtopicCount;
	}





	public String getId() {
		return id;
	}





	public void setId(String id) {
		this.id = id;
	}





	public String getTitle() {
		return title;
	}





	public void setTitle(String title) {
		this.title = title;
	}





	public String getDescription() {
		return description;
	}





	public void setDescription(String description) {
		this.description = description;
	}





	public Long getTopicCount() {
		return topicCount;
	}





	public void setTopicCount(Long topicCount) {
		this.topicCount = topicCount;
	}





	public Long getSubtopicCount() {
		return subtopicCount;
	}





	public void setSubtopicCount(Long subtopicCount) {
		this.subtopicCount = subtopicCount;
	}


	
}
