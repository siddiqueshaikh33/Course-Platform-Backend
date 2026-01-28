package com.example.demo.Entity;

import java.time.Instant;
import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(
    name = "user_subtopic_progress",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"user_id", "subtopic_id"})
    }
)
public class UserSubtopicProgress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // MANY progress records → ONE user
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "userId", nullable = false)
    private User user;

    // MANY progress records → ONE subtopic
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subtopicId", nullable = false)
    private SubTopic subTopic;

    private boolean completed;

    @Column(name = "completed_at")
    private LocalDateTime completedAt;

	public UserSubtopicProgress() {
		super();
		// TODO Auto-generated constructor stub
	}

	public UserSubtopicProgress(User user, SubTopic subTopic, boolean completed, LocalDateTime completedAt) {
		super();
		this.user = user;
		this.subTopic = subTopic;
		this.completed = completed;
		this.completedAt = completedAt;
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

	public SubTopic getSubTopic() {
		return subTopic;
	}

	public void setSubTopic(SubTopic subTopic) {
		this.subTopic = subTopic;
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
