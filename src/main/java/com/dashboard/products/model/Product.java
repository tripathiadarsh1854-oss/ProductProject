package com.dashboard.products.model;

import jakarta.persistence.*;

@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "product_name" , nullable = false)
    private String ProductName;
    @Column(name = "market_score" , nullable = false)
    private Integer MarketScore;

    public Product() {}

    public Product(String ProductName, Integer MarketScore) {
        this.ProductName = ProductName;
        this.MarketScore = MarketScore;
    }

    public Long getId() { return id;}
    public void setId(Long id) { this.id = id;}

    public String getProductName() {return ProductName;}
    public void setProductName(String ProductName) {this.ProductName = ProductName;}

    public Integer getMarketScore() {return MarketScore;}
    public void setMarketScore(Integer MarketScore) {this.MarketScore = MarketScore;}
}
