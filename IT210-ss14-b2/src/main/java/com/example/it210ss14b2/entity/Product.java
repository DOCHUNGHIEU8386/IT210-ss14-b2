package com.example.it210ss14b2.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private int stock;

    public Long getId() { return id; }

    public int getStock() { return stock; }

    public void setStock(int stock) { this.stock = stock; }
}