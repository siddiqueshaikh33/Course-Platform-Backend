package com.example.demo.Contoller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Dto.UserDetailsDto;
import com.example.demo.Service.AuthService;

import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Authentication", description = "Register & Login APIs")
@RestController
@RequestMapping("api/auth")
public class AuthController {
	
	private AuthService authService;

	public AuthController(AuthService authService) {
		super();
		this.authService = authService;
	}
	
	@PostMapping("/login")
	public ResponseEntity<Map<String, Object>> verifyUser(@RequestBody UserDetailsDto userDetails)  {
	    try {
	        HashMap<String, Object> map2 = new HashMap<>();
	        String email = userDetails.getEmail();
	        String password = userDetails.getPassword();
	        map2 = authService.authenticUser(email, password);
	        return ResponseEntity.ok().body(map2);
	    } catch (Exception e) {
	        return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
	    }
	}


}
