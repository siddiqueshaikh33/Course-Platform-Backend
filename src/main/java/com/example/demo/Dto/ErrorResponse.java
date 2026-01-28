package com.example.demo.Dto;



import java.time.Instant;

public record ErrorResponse(
    String error,
    String message,
    Instant timestamp
) {}
