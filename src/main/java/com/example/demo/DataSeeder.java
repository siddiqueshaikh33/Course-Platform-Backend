package com.example.demo;

import java.io.InputStream;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import com.example.demo.Dto.CourseSeedData;
import com.example.demo.Dto.CourseSeedWrapper;
import com.example.demo.Dto.SubtopicSeedDto;
import com.example.demo.Dto.TopicSeedData;
import com.example.demo.Entity.Course;
import com.example.demo.Entity.SubTopic;
import com.example.demo.Entity.Topic;
import com.example.demo.Repository.CourseRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

@Component
public class DataSeeder implements CommandLineRunner{
  
	private CourseRepository courseRepository;
	
	@Autowired
	private ObjectMapper objectMapper;
	
	
	public DataSeeder(CourseRepository courseRepository) {
		super();
		this.courseRepository = courseRepository;
	}


	@Override
	public void run(String... args) throws Exception {
		 
		if(courseRepository.count() > 0) {
			return;
		}
		
		InputStream iStream = new ClassPathResource("data.json").getInputStream();
		
		CourseSeedWrapper wrapper =
			    objectMapper.readValue(iStream, CourseSeedWrapper.class);
		
		List<CourseSeedData> courseSeedDatas = wrapper.getCourses();
		System.out.println(courseSeedDatas);
		
		for(CourseSeedData courseSeedData: courseSeedDatas) {
			Course course = new Course();
			course.setId(courseSeedData.getId());
			course.setTitle(courseSeedData.getTitle());
			course.setDescription(courseSeedData.getDescription());
			
			for(TopicSeedData topicSeedData: courseSeedData.getTopics()) {
				Topic topic = new Topic();
				topic.setId(topicSeedData.id);
				topic.setTitle(topicSeedData.getTitle());
				topic.setCourse(course);
				
				for(SubtopicSeedDto subtopicSeedDto: topicSeedData.getSubtopics()) {
				    SubTopic subTopic = new SubTopic();
				    subTopic.setId(subtopicSeedDto.getId());
				    subTopic.setTitle(subtopicSeedDto.getTitle());
				    subTopic.setContent(subtopicSeedDto.getContent());
				    subTopic.setTopic(topic);
				    
				    topic.getSubTopics().add(subTopic);
				}
				course.getTopics().add(topic);	
			}
			
			courseRepository.save(course);
		}
		
		System.out.println("Course Added in Database");
		
	}
	
	
}
