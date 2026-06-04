package com.shopiq.backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)  // No two users with same email
    private String email;

    @Column(nullable = false)
    private String password;                  // Will be stored encrypted

    @Column(nullable = false)
    private String role;                      // "USER" or "ADMIN"
}