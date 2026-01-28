package com.example.demo.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Optional;

import org.springframework.security.web.util.ThrowableCauseExtractor;
import org.springframework.stereotype.Service;

import com.example.demo.Dto.SubtopicProgressResponseDto;
import com.example.demo.Entity.Enrollment;
import com.example.demo.Entity.SubTopic;
import com.example.demo.Entity.User;
import com.example.demo.Entity.UserSubtopicProgress;
import com.example.demo.Repository.CourseRepository;
import com.example.demo.Repository.EnrollmentRepository;
import com.example.demo.Repository.SubtopicRepo;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Repository.UserSuptopicProgressRepo;

@Service
public class taskCompletionService {
    
	private UserSuptopicProgressRepo userSuptopicProgressRepo;
	private UserRepository userRepository;
	private CourseRepository courseRepository;
    private SubtopicRepo subtopicRepo;
    private EnrollmentRepository enrollmentRepository;
    
    
	
	public taskCompletionService(UserSuptopicProgressRepo userSuptopicProgressRepo, UserRepository userRepository,
			CourseRepository courseRepository, SubtopicRepo subtopicRepo, EnrollmentRepository enrollmentRepository) {
		super();
		this.userSuptopicProgressRepo = userSuptopicProgressRepo;
		this.userRepository = userRepository;
		this.courseRepository = courseRepository;
		this.subtopicRepo = subtopicRepo;
		this.enrollmentRepository = enrollmentRepository;
	}

	public SubtopicProgressResponseDto completeTask(String subTopicId, String email) {
		User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("user not found"));
		
		SubTopic subTopic = subtopicRepo.findById(subTopicId).orElseThrow(() -> new RuntimeException("Sub topic not found"));
		
		Enrollment enrollment = enrollmentRepository.findByUserIdAndCourseId(user.getId(), subTopic.getTopic().getCourse().getId())
				.orElseThrow(() -> new RuntimeException("User not enrolled in course"));
		
		Optional<UserSubtopicProgress> existingOptional = userSuptopicProgressRepo.findByUser_IdAndSubTopic_Id(user.getId(), subTopicId);
		
		if(existingOptional.isPresent()) {
			return mapResponse(existingOptional.get());
		}

		 UserSubtopicProgress progress = new UserSubtopicProgress();
		 progress.setUser(user);
		 progress.setSubTopic(subTopic);
		 progress.setCompleted(true);
		 progress.setCompletedAt(LocalDateTime.now());
		 
		 userSuptopicProgressRepo.save(progress);
		 return mapResponse(progress);
		 
	}

	private SubtopicProgressResponseDto mapResponse(UserSubtopicProgress userSubtopicProgress) {
		return new SubtopicProgressResponseDto(userSubtopicProgress.getSubTopic().getId(), userSubtopicProgress.isCompleted(), userSubtopicProgress.getCompletedAt());	
	}
}
