package com.icefek.librarySystem.util;

public enum FormatConstant {
    ENDING("============================");
    private final String value;
    FormatConstant(String s) {
        this.value = s;
    }
    public String get(){
        return value;
    }
}
