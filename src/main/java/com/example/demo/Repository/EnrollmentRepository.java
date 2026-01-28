package com.example.demo.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Enrollment;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Integer>{
	
  Optional<Enrollment> findByUserIdAndCourseId(int userId, String courseId);
  
  
}
