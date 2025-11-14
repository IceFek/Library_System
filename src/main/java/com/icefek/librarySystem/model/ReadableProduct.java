package com.icefek.librarySystem.model;
import com.icefek.librarySystem.util.*;
public class ReadableProduct extends Product {
    private String author;
    public ReadableProduct(String title,String author,ProductType type,double price) {
        super(title,type,price);
        this.author=author;
    }
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }

    @Override
    public String toString(){
        System.out.printf("|Shown item: %s;\n  |Item type: %s;\n  |Item price: %.2f;\n  |Item author: %s;\n%s",getTitle(),getType(),getPrice(),getAuthor(), FormatConstant.ENDING.get());
        return "";
    }
}
