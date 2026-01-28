package com.example.demo.Dto;

import java.util.List;

import com.example.demo.Entity.Topic;

public class CourseSeedData {
	
	private String id;
	
	private String title;
	
	private String description;
	
	private List<TopicSeedData> topics;

	public CourseSeedData() {
		super();
		// TODO Auto-generated constructor stub
	}

	public CourseSeedData(String id,String title, String description, List<TopicSeedData> topics) {
		super();
		this.id = id;
		this.title = title;
		this.description = description;
		this.topics = topics;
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

	public List<TopicSeedData> getTopics() {
		return topics;
	}

	public void setTopics(List<TopicSeedData> topics) {
		this.topics = topics;
	}
	
	
	
	

}
