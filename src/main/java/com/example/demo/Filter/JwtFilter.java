package com.example.demo.Filter;

import java.io.IOException;
import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.demo.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {
	

	private JwtUtil jwtUtil;
	


	public JwtFilter(JwtUtil jwtUtil) {
		super();
		this.jwtUtil = jwtUtil;
	}



	@Override
	protected void doFilterInternal(
	        HttpServletRequest request,
	        HttpServletResponse response,
	        FilterChain filterChain
	) throws ServletException, IOException {
		
	
		if (request.getRequestURI().contains("swagger")) {
		    filterChain.doFilter(request, response);
		    return;
		}

		
	    String authHeader = request.getHeader("Authorization");

	    System.out.println("HEADER = " + authHeader);

	    if (authHeader == null || !authHeader.startsWith("Bearer ")) {
	        filterChain.doFilter(request, response);
	        return;
	    }

	    // ✅ CORRECT extraction
	    String token = authHeader.replace("Bearer ", "").trim();

	    System.out.println("TOKEN = " + token);

	    if (jwtUtil.isValid(token)) {
	        String email = jwtUtil.extractEmailId(token);

	        UsernamePasswordAuthenticationToken authentication =
	                new UsernamePasswordAuthenticationToken(
	                        email,
	                        null,
	                        List.of()
	                );

	        SecurityContextHolder.getContext()
	                .setAuthentication(authentication);

	        System.out.println("AUTH SET = " + authentication);
	    }

	    System.out.println("AUTH FINAL = " +
	            SecurityContextHolder.getContext().getAuthentication());

	    filterChain.doFilter(request, response);
	}
}
