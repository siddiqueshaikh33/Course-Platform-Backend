package com.example.demo.Entity;

import java.time.LocalDateTime;


import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "enrollment", uniqueConstraints = {
		@UniqueConstraint(columnNames = {"User_id", "Course_id"})
})
public class Enrollment {
    
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@ManyToOne( fetch = FetchType.LAZY)
	@JoinColumn(name = "UserId", nullable = false)
	private User user;
	
	@ManyToOne( fetch = FetchType.LAZY)
	@JoinColumn(name = "CourseId", nullable = false)
	private Course course;
	 
    private LocalDateTime enrolledAt;
    
    @PrePersist
	protected void onCreate() {
		this.enrolledAt = LocalDateTime.now();
    }

	public Enrollment() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Enrollment(User user, Course course) {
		super();
		this.user = user;
		this.course = course;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Course getCourse() {
		return course;
	}

	public void setCourse(Course course) {
		this.course = course;
	}

	public LocalDateTime getEnrolledAt() {
		return enrolledAt;
	}

	
    
    
}
