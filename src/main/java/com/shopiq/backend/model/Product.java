package com.shopiq.backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Data                        // Lombok: auto-generates getters, setters, toString
@Entity                      // Tells JPA: this class = a database table
@Table(name = "products")    // The table will be named "products" in MySQL
public class Product {

    @Id                                                    // This is the Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY)    // Auto-increment (1, 2, 3...)
    private Long id;

    @Column(nullable = false)           // This column cannot be empty
    private String name;

    private String description;

    @Column(nullable = false)
    private Double price;

    private String imageUrl;

    @Column(nullable = false)
    private Integer stock;              // How many items are available

    private String category;
}