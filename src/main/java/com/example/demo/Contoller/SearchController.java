package com.example.demo.Contoller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Dto.SearchResultDto;
import com.example.demo.Service.SearchService;

import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Search", description = "Public search APIs")
@RestController
@RequestMapping("/api")
public class SearchController {
    private SearchService searchService;

	public SearchController(SearchService searchService) {
		super();
		this.searchService = searchService;
	}
    
    
	@GetMapping("/search")
	public ResponseEntity<SearchResultDto> search(@RequestParam("q") String query) {
		try {
			SearchResultDto searchResultDto = searchService.fetchSearchedData(query);
			return ResponseEntity.ok().body(searchResultDto);
		}catch (Exception e) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}
	}
}
