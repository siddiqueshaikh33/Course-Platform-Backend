package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.example.demo.Dto.GetCourseDto;
import com.example.demo.Entity.Course;


@Repository
public interface CourseRepository extends JpaRepository<Course, String>{
    
	@Query("""
			SELECT new com.example.demo.Dto.GetCourseDto(
			    c.id,
			    c.title,
			    c.description,
			    COUNT(DISTINCT t.id),
			    COUNT(DISTINCT st.id)
			)
			FROM Course c
			LEFT JOIN c.topics t
			LEFT JOIN t.subTopics st
			GROUP BY c.id, c.title, c.description
			""")
			List<GetCourseDto> findAllCourseWithCounts();
	
	
	  
	@Query("""
		    SELECT DISTINCT c
		    FROM Course c
		    JOIN c.topics t
		    JOIN t.subTopics st
		    WHERE LOWER(c.title) LIKE LOWER(CONCAT('%', :q, '%'))
		       OR LOWER(c.description) LIKE LOWER(CONCAT('%', :q, '%'))
		       OR LOWER(t.title) LIKE LOWER(CONCAT('%', :q, '%'))
		       OR LOWER(st.title) LIKE LOWER(CONCAT('%', :q, '%'))
		       OR LOWER(st.content) LIKE LOWER(CONCAT('%', :q, '%'))
		""")
		List<Course> searchCourses(String q);


}
