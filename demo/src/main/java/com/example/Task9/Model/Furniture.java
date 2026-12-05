package com.example.Task9.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity 
public class Furniture {
    
    @Id 
    private long furnitureId;
    private String furnitureName;
    private String furnitureCategory;
    private String material;
    private String brand;
    private double price;
    private int stockQuantity;
    private int warrantyYears;
    public long getFurnitureId() {
        return furnitureId;
    }
    public void setFurnitureId(long furnitureId) {
        this.furnitureId = furnitureId;
    }
    public String getFurnitureName() {
        return furnitureName;
    }
    public void setFurnitureName(String furnitureName) {
        this.furnitureName = furnitureName;
    }
    public String getFurnitureCategory() {
        return furnitureCategory;
    }
    public void setFurnitureCategory(String furnitureCategory) {
        this.furnitureCategory = furnitureCategory;
    }
    public String getMaterial() {
        return material;
    }
    public void setMaterial(String material) {
        this.material = material;
    }
    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public int getStockQuantity() {
        return stockQuantity;
    }
    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }
    public int getWarrantyYears() {
        return warrantyYears;
    }
    public void setWarrantyYears(int warrantyYears) {
        this.warrantyYears = warrantyYears;
    }

}
