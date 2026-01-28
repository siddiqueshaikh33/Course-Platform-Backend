package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Dto.CompletedSubtopicDTO;
import com.example.demo.Dto.EnrollmentProgressResponseDTO;
import com.example.demo.Entity.Enrollment;
import com.example.demo.Entity.User;
import com.example.demo.Entity.UserSubtopicProgress;
import com.example.demo.Repository.CourseRepository;
import com.example.demo.Repository.EnrollmentRepository;
import com.example.demo.Repository.SubtopicRepo;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Repository.UserSuptopicProgressRepo;


@Service
public class ProgressDetailsService {
    
	private UserRepository userRepository;
	
	private EnrollmentRepository enrollmentRepository;
	
	private CourseRepository courseRepository;
	
	private UserSuptopicProgressRepo userSuptopicProgressRepo;
	
	private SubtopicRepo subtopicRepo;

	
	public ProgressDetailsService(UserRepository userRepository, EnrollmentRepository enrollmentRepository,
			CourseRepository courseRepository, UserSuptopicProgressRepo userSuptopicProgressRepo, SubtopicRepo subtopicRepo) {
		super();
		this.userRepository = userRepository;
		this.enrollmentRepository = enrollmentRepository;
		this.courseRepository = courseRepository;
		this.userSuptopicProgressRepo = userSuptopicProgressRepo;
		this.subtopicRepo = subtopicRepo;
	}
	
	public EnrollmentProgressResponseDTO getProgressData(String email, int enrollmentId) {
		
		User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("Unauthorized User"));
		
		Enrollment enrollment = enrollmentRepository.findById(enrollmentId).orElseThrow(() ->  new RuntimeException("User have not enrolled Course"));
		
		List<UserSubtopicProgress> listCompletedByUser = userSuptopicProgressRepo.findByUser_Id(user.getId());
		
		if(listCompletedByUser.size() == 0) {
			throw new RuntimeException("Yet have not completed and subtopics!");
		}
		
		System.out.print(enrollmentId);
		
		String courseId = enrollment.getCourse().getId();
		
		String courseTitle = enrollment.getCourse().getTitle();
		
		int totalSubtopic = subtopicRepo.countByCourseId(courseId);
		
		int completedCount = listCompletedByUser.size();
		
		  double percentage = totalSubtopic == 0
	                ? 0
	                : Math.round(((double) completedCount / totalSubtopic) * 10000.0) / 100.0;
		
		List<CompletedSubtopicDTO> list = listCompletedByUser.stream()
				.map(ItemComplete -> new CompletedSubtopicDTO(
						ItemComplete.getSubTopic().getId(),
						ItemComplete.getSubTopic().getTitle(),
						ItemComplete.getCompletedAt())).toList();
		
		
		  return new EnrollmentProgressResponseDTO(
                enrollmentId,
                courseId,
                courseTitle,
                totalSubtopic,
                completedCount,
                percentage,
                list
        );
	}
}
