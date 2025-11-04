package com.icefek.librarySystem;

import com.icefek.librarySystem.model.AdditionalProduct;
import com.icefek.librarySystem.model.ProductType;
import com.icefek.librarySystem.model.ReadableProduct;

public class Main {
    public static void main(String[] args){
        System.out.println("Hello World");
        AdditionalProduct product = new AdditionalProduct("Excalibur",ProductType.PEN,0.75);
        ReadableProduct book = new ReadableProduct("Pet cementary","Stephen King", ProductType.BOOK,50);
        book.toString();
    }
}
