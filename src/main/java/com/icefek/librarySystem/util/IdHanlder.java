package com.icefek.librarySystem.util;

public abstract class IdHanlder {
    public static long idCount = 0;
    public static String generateId(){
        return Long.toString(idCount++);
    }
}
