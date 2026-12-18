package com.pluralsight.sneakerdrops.models;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "sneakers")
public class Sneaker {
    // 6 Private fields with column names
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sneaker_id")
    private int sneakerId;

    @Column(name = "brand")
    private String brand;

    @Column(name = "model")
    private String model;

    @Column(name = "price")
    private BigDecimal price;

    @Column(name = "release_year")
    private int releaseYear;

    @Column(name = "limited_edition")
    private boolean limitedEdition;

    // Empty constructor
    public Sneaker() {}

    // Constructor with 4 parameters
    public Sneaker(int sneakerId, String brand, String model, BigDecimal price, int releaseYear, boolean limitedEdition) {
        this.sneakerId = sneakerId;
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.releaseYear = releaseYear;
        this.limitedEdition = limitedEdition;
    }

    // Getters/Setters
    public int getSneakerId() {return sneakerId;}

    public Sneaker setSneakerId(int sneakerId) {
        this.sneakerId = sneakerId;
        return this;
    }

    public String getBrand() {return brand;}

    public Sneaker setBrand(String brand) {
        this.brand = brand;
        return this;
    }

    public String getModel() {return model;}

    public Sneaker setModel(String model) {
        this.model = model;
        return this;
    }

    public BigDecimal getPrice() {return price;}

    public Sneaker setPrice(BigDecimal price) {
        this.price = price;
        return this;
    }

    public int getReleaseYear() {return releaseYear;}

    public Sneaker setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
        return this;
    }

    public boolean isLimitedEdition() {return limitedEdition;}

    public Sneaker setLimitedEdition(boolean limitedEdition) {
        this.limitedEdition = limitedEdition;
        return this;
    }
}