package com.icefek.librarySystem;

import com.icefek.librarySystem.model.AdditionalProduct;
import com.icefek.librarySystem.model.ProductType;

public class Main {
    public static void main(String[] args){
        System.out.println("Hello World");
        AdditionalProduct product = new AdditionalProduct();
        product.setType(ProductType.PEN);
        System.out.println(product.getProductType());
    }
}
