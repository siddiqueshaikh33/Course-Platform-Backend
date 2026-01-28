package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Dto.CourseSeedData;
import com.example.demo.Dto.GetCourseDto;
import com.example.demo.Dto.SubtopicSeedDto;
import com.example.demo.Dto.TopicSeedData;
import com.example.demo.Entity.Course;
import com.example.demo.Repository.CourseRepository;


@Service
public class CourseService {
    
	private CourseRepository courseRepository;
    
	
	public CourseService(CourseRepository courseRepository) {
		super();
		this.courseRepository = courseRepository;
	}
	
	public List<GetCourseDto> fetchAllCourse() {
		List<GetCourseDto> courseDtos = courseRepository.findAllCourseWithCounts();
		return courseDtos;
		
	}
	
	public CourseSeedData fetchById(String courseString) {
		
		Course course = courseRepository.findById(courseString).orElseThrow(()-> new RuntimeException("Course not found"));
		
		List<TopicSeedData> topicList =
		        course.getTopics().stream()
		                .map(topic -> new TopicSeedData(
		                        topic.getId(),
		                        topic.getTitle(),
		                        topic.getSubTopics().stream()
		                                .map(st -> new SubtopicSeedDto(
		                                        st.getId(),
		                                        st.getTitle(),
		                                        st.getContent()
		                                ))
		                                .toList()
		                ))
		                .toList();
        
		return new CourseSeedData(course.getId(), course.getTitle(), course.getDescription(), topicList);
	}
}
