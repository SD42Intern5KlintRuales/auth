package com.example.demo.dto;

public record UserResponse(
        String userId,
        String firstName,
        String lastName,
        String email
) {
}
