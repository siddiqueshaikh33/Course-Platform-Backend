package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.Entity.SubTopic;

public interface SubtopicRepo extends JpaRepository<SubTopic, String>{
         
	@Query("""
		    SELECT COUNT(s)
		    FROM SubTopic s
		    JOIN s.topic t
		    JOIN t.course c
		    WHERE c.id = :courseId
		""")
		int countByCourseId(@Param("courseId") String courseId);


}
