package com.example.demo.Entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table
public class Topic {
   

    @Id
    private String id;   

    private String title;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;
    
    
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "topic", orphanRemoval = true)
    private List<SubTopic> subTopics = new ArrayList<>();


	public Topic() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Topic(String title, Course course, List<SubTopic> subTopics) {
		super();
		this.title = title;
		this.course = course;
		this.subTopics = subTopics;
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


	public Course getCourse() {
		return course;
	}


	public void setCourse(Course course) {
		this.course = course;
	}


	public List<SubTopic> getSubTopics() {
		return subTopics;
	}


	public void setSubTopics(List<SubTopic> subTopics) {
		this.subTopics = subTopics;
	}
    
    
}
