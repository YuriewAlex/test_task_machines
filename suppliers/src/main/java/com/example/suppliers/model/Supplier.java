package com.example.suppliers.model;

import jakarta.persistence.*;

@Entity
public class Supplier {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false, unique = true) private String name;

    public Long getId() { return id; }
    public String getName() { return name; }
}
