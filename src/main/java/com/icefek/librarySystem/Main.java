package com.icefek.librarySystem;
import com.icefek.librarySystem.model.*;


public class Main {
    public static void main(String[] args){
        TemproraryDataBase.doAllThings();
        System.out.println(TemproraryDataBase.productDataBase.keySet());
        RegularUser user1 = new RegularUser("Bohdan","pipiska");
        user1.buyProduct(TemproraryDataBase.productDataBase.get("0"));
        user1.buyProduct(TemproraryDataBase.productDataBase.get("1"));
        user1.showInventory();
    }
}
