package com.example.demo.Service;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Dto.CourseResultDto;
import com.example.demo.Dto.MatchResultDto;
import com.example.demo.Dto.SearchResultDto;
import com.example.demo.Entity.Course;
import com.example.demo.Entity.SubTopic;
import com.example.demo.Entity.Topic;
import com.example.demo.Repository.CourseRepository;

@Service
public class SearchService {
     
	private CourseRepository courseRepository;

	public SearchService(CourseRepository courseRepository) {
		super();
		this.courseRepository = courseRepository;
	}
	
	
	public SearchResultDto fetchSearchedData(String query) {
		
		List<Course> listCourses = courseRepository.searchCourses(query);
		List<CourseResultDto> listResultDtos = new ArrayList<>();
	    
		for(Course course: listCourses) {
		  CourseResultDto courseResultDto = new CourseResultDto();
		  courseResultDto.setCourseId(course.getId());
		  courseResultDto.setCourseTitle(course.getTitle());
		  
		  List<MatchResultDto> matches = new ArrayList<>();
		  
		  for(Topic topic:course.getTopics()) {
			  for(SubTopic subTopic: topic.getSubTopics()) {
				  
				  if(subTopic.getTitle().toLowerCase().contains(query)) {
					  matches.add(new MatchResultDto(
							  "subtopic", 
							  topic.getTitle(),
							  subTopic.getId(),
							  subTopic.getTitle(),
							  subTopic.getContent().subSequence(0, 60) + "..."));
					    
				  }
				  
				  if(subTopic.getContent().toLowerCase().contains(query)) {
					  matches.add(new MatchResultDto(
							  "content", 
							  topic.getTitle(),
							  subTopic.getId(),
							  subTopic.getTitle(),
							  subTopic.getContent().subSequence(0, 60) + "..."));
					    
				  }
				  
			  } 
		  }
		  
		  courseResultDto.setMatchResultDtos(matches);
		  listResultDtos.add(courseResultDto);
		}
		
		return new SearchResultDto(query, listResultDtos);
	}
}
