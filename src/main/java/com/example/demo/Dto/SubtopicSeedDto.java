package com.example.demo.Dto;

public class SubtopicSeedDto {
    public String id;
    public String title;
    public String content;
    
	public SubtopicSeedDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public SubtopicSeedDto(String id, String title, String content) {
		super();
		this.id = id;
		this.title = title;
		this.content = content;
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

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}
    
    
}
