package com.example.demo.Dto;

import java.util.List;

public class TopicSeedData {
	 public String id;
	    public String title;
	    public List<SubtopicSeedDto> subtopics;
	    
		public TopicSeedData() {
			super();
			// TODO Auto-generated constructor stub
		}

		public TopicSeedData(String id, String title, List<SubtopicSeedDto> subtopics) {
			super();
			this.id = id;
			this.title = title;
			this.subtopics = subtopics;
		}

		public String getId() {
			return id;
		}

		public void setId(String id) {
			this.id = id;
		}

		public String getTitle() {
			return title;
		}

		public void setTitle(String title) {
			this.title = title;
		}

		public List<SubtopicSeedDto> getSubtopics() {
			return subtopics;
		}

		public void setSubtopics(List<SubtopicSeedDto> subtopics) {
			this.subtopics = subtopics;
		}
	    
	    
}
