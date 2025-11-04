package com.icefek.librarySystem.model;

public abstract class Product {
    private String title,shortDescription,description;
    private ProductType type;
    private double price;

    public Product(){
        title = "Untitled";
        shortDescription = "No info";
        description = "No  description";
        price = 0.1;
    }

    public Product(String title, String shortDescription, String description, double price){
        this.title = title;
        this.shortDescription = shortDescription;
        this.description = description;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getShortDescription() {
        return shortDescription;
    }

    public void setShortDescription(String shortDescription) {
        this.shortDescription = shortDescription;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) throws IllegalArgumentException{
        if (price <= 0){
            throw new IllegalArgumentException("Price must be greater than 0");
        }
        this.price = price;
    }

    public final void setType(ProductType type){
        this.type = type;
    }
    public ProductType getType() {
        return type;
    }
}
