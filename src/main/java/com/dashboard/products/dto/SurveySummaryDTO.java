package com.dashboard.products.dto;

public class SurveySummaryDTO {
    private Long id;
    private String ProductName;
    private Integer MarketScore;

    public SurveySummaryDTO() {}

    public SurveySummaryDTO(Long id, String ProductName, Integer MarketScore) {
        this.id = id;
        this.ProductName = ProductName;
        this.MarketScore = MarketScore;
    }

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getProductName() {return ProductName;}
    public void setProductName(String ProductName) {this.ProductName = ProductName;}

    public Integer getMarketScore() {return MarketScore;}
    public void setMarketScore(Integer MarketScore) {this.MarketScore = MarketScore;}
}
