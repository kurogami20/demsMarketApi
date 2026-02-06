package com.demsMarket.api.model;

import jakarta.persistence.*;

import lombok.Data;

@Data
@Entity
@Table(name = "products")
public class product {
    
// mise en place de l'id auto increment
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

// mise en place du nom du produit
    @Column(name="product_name", nullable = false)
    private String productName;

// mise en place de la description du produit
    @Column(name="product_description", nullable = false)
    private String description;

// mise en place du prix du produit
    @Column(name="product_price", nullable = false)
    private double price;
}
