package com.example.demo.Contoller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Dto.UserDetailsDto;
import com.example.demo.Entity.User;
import com.example.demo.Service.UserService;

import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Authentication", description = "Register & Login APIs")
@RestController
@RequestMapping("/api/auth")
public class UserController {
   
	private UserService userService;

	public UserController(UserService userService) {
		super();
		this.userService = userService;
	}
	
	
	@PostMapping("/register")
	public ResponseEntity<?> registerUser(@RequestBody UserDetailsDto userDetailsDto) {
	    try {
	        User user = new User();
	        user.setEmail(userDetailsDto.getEmail());
	        user.setPassword(userDetailsDto.getPassword()); // encode in service

	        User savedUser = userService.register(user);
	        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("id", savedUser.getId(), "email", savedUser.getEmail(), "message", "User registered Successfully"));

	    } catch (Exception e) {
	        return ResponseEntity
	                .status(HttpStatus.BAD_REQUEST)
	                .body(Map.of("error", e.getMessage()));
	    }
	}

}
