package com.shopiq.backend.dto;

import lombok.Data;
import lombok.AllArgsConstructor;

@Data
@AllArgsConstructor       // Lombok generates a constructor with all fields
public class AuthResponse {
    private String token;
    private String name;
    private String role;
}