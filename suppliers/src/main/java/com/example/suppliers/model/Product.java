package com.example.suppliers.model;

import jakarta.persistence.*;

@Entity
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Enumerated(EnumType.STRING) @Column(nullable = false) private ProductType type;
    @Column(nullable = false, unique = true) private String name;

    public Long getId() { return id; }
    public ProductType getType() { return type; }
    public String getName() { return name; }
}
