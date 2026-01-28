package com.example.demo.Dto;

public class MatchResultDto {
   
	  private String type;          // "subtopic" or "content"
	    private String topicTitle;
	    private String subtopicId;
	    private String subtopicTitle;
	    private String snippet;
	    
	   
	    
		public MatchResultDto() {
			super();
			// TODO Auto-generated constructor stub
		}
		
		
		public MatchResultDto(String type, String topicTitle, String subtopicId, String subtopicTitle, String snippet) {
			super();
			this.type = type;
			this.topicTitle = topicTitle;
			this.subtopicId = subtopicId;
			this.subtopicTitle = subtopicTitle;
			this.snippet = snippet;
		}


		public String getType() {
			return type;
		}
		public void setType(String type) {
			this.type = type;
		}
		public String getTopicTitle() {
			return topicTitle;
		}
		public void setTopicTitle(String topicTitle) {
			this.topicTitle = topicTitle;
		}
		public String getSubtopicId() {
			return subtopicId;
		}
		public void setSubtopicId(String subtopicId) {
			this.subtopicId = subtopicId;
		}
		public String getSubtopicTitle() {
			return subtopicTitle;
		}
		public void setSubtopicTitle(String subtopicTitle) {
			this.subtopicTitle = subtopicTitle;
		}
		public String getSnippet() {
			return snippet;
		}
		public void setSnippet(String snippet) {
			this.snippet = snippet;
		}
}
