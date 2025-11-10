package com.icefek.librarySystem.model;
import java.util.*;
public abstract class TemproraryDataBase {
    public static Map<String,Product> productDataBase = new HashMap<>();
    public static Map<String,User> userDataBase = new HashMap<>();

    public static void doAllThings(){
        Product product1 = new ReadableProduct("TestTitle", "TestAuthor",ProductType.BOOK,50.00);
        Product product2 = new AdditionalProduct("Excalibur",ProductType.PEN,50.00);
        productDataBase.put(product1.getId(),product1);
        productDataBase.put(product2.getId(),product2);

        User user1 = new Admin("Admin","admin");
        User user2 = new RegularUser("User","user");
        userDataBase.put(user1.getId(),user1);
        userDataBase.put(user2.getId(),user2);
    }

    public static Optional<Product> findByTitle(String title) {
        Product returnProduct = null;
        for(Product product : productDataBase.values()){
            if(product.getTitle().equals(title)){
                returnProduct  = product;
            }
        }
        return Optional.ofNullable(returnProduct);
    }
}
