package com.example.demo.Service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.JwtUtil;
import com.example.demo.Entity.User;

import com.example.demo.Repository.UserRepository;


import java.util.HashMap;

@Service
public class AuthService {
   
	private UserRepository userRepository;
	
	private PasswordEncoder passwordEncoder;
	
	private JwtUtil jwtUtil;
	
	

	public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
		super();
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtUtil = jwtUtil;
	}

	
	
	public HashMap<String, Object> authenticUser(String email, String Password) {
		User user  =  userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
		
	  boolean flag = passwordEncoder.matches(Password, user.getPassword());
	  
	  if(!flag) {
		  throw new RuntimeException("password not match");
	  }
	 
	  HashMap<String, Object> map = new HashMap<>();
	  String token = jwtUtil.createToken(email);
	  map.put("token", token);
	  map.put("email", email);
	  map.put("ExpiresIn", jwtUtil.getExpirationTime());
	  
	  return map;
		
	}
	
	
}
