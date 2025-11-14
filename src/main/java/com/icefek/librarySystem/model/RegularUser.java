package com.icefek.librarySystem.model;
import com.icefek.librarySystem.util.FormatConstant;

import java.util.*;
public class RegularUser extends User {
    private double balance;
    private int index = 0;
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
        System.out.printf("%s\n=      USER INVENTORY      =\n%s", FormatConstant.ENDING.get(),FormatConstant.ENDING.get());
        for (Product product : inventory.values()){
            ++index;
            if (product instanceof ReadableProduct){
                product = (ReadableProduct) product;
            }
            System.out.printf("\n%d.", index);
            product.toString();
        }
    }
}
