package com.example.demo.Service;

import java.util.Optional;

import org.springframework.aop.ThrowsAdvice;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Course;
import com.example.demo.Entity.Enrollment;
import com.example.demo.Entity.User;
import com.example.demo.Repository.CourseRepository;
import com.example.demo.Repository.EnrollmentRepository;
import com.example.demo.Repository.UserRepository;

@Service
public class EnrollmentService {
     
	private UserRepository userRepository;
	private EnrollmentRepository enrollmentRepository;
	private CourseRepository courseRepository;

	public EnrollmentService(EnrollmentRepository enrollmentRepository, UserRepository userRepository, CourseRepository courseRepository) {
		super();
		this.enrollmentRepository = enrollmentRepository;
		this.userRepository = userRepository;
		this.courseRepository = courseRepository;
	}
	
	public Enrollment getEnrollment(String courseId, String email) {
		
		User user = userRepository.findByEmail(email).orElseThrow(() ->new RuntimeException("User not found"));
		
		Course course = courseRepository.findById(courseId).orElseThrow(() -> new RuntimeException("Course with id 'invalid-course' does not exist"));
		
		Optional<Enrollment> enOptional = enrollmentRepository.findByUserIdAndCourseId(user.getId(), courseId);
		
		if(!enOptional.isEmpty()) {
			throw new RuntimeException("Already Enrolled!");
		}
		
		Enrollment enrollment = new Enrollment(user, course);
		
		return enrollmentRepository.save(enrollment);
	}
}
