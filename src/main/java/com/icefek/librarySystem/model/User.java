package com.icefek.librarySystem.model;

import com.icefek.librarySystem.util.IdHanlder;

import java.util.UUID;

public abstract class User {
    private final String id;
    private String userName,password;

    public User(String userName, String password) {
        id = IdHanlder.generateId();
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    public String getId() {
        return id;
    }
}
