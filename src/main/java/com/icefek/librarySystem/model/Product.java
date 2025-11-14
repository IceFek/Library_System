package com.icefek.librarySystem.model;

import com.icefek.librarySystem.util.FormatConstant;
import com.icefek.librarySystem.util.IdHanlder;

import java.util.UUID;

public abstract class Product {
    private String title,shortDescription,description;
    private ProductType type;
    private final String id;
    private double price;

    {
        shortDescription = "No info";
        description = "No description";
        id = IdHanlder.generateId();
    }

    public Product(String title,ProductType type,double price){
        this.title = title;
        this.type = type;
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
    @Override
    public String toString(){
        System.out.printf("|Shown item: %s;\n  |Item type: %s;\n  |Item price: %.2f;\n%s",title,type,price, FormatConstant.ENDING.get());
        return "";
    }
    public String getId(){
        return id;
    }
}
