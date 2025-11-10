package com.icefek.librarySystem.model;
import java.util.*;
public class RegularUser extends User {
    private double balance;
    private final Map<String, Product> inventory = new HashMap<>();
    {
        balance = 1223.00;
    }
    public RegularUser(String userName, String password) {
        super(userName, password);
    }
    public void buyProduct(Product product){
        if (balance >= product.getPrice()) {
            balance -= product.getPrice();
            inventory.put(product.getId(),product);
            TemproraryDataBase.productDataBase.remove(product.getId());
        }
        else{
            System.out.println("Sorry,but you don't have enough money :(");
        }
    }
    public void showInventory(){
        System.out.print("============================\n=      USER INVENTORY      =\n============================");
        for (Product product : inventory.values()){
            int index = 0;
            index++;
            if (product instanceof ReadableProduct){
                product = (ReadableProduct) product;
            }
            System.out.printf("\n%d.", index);
            product.toString();
        }
    }
}
