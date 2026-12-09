package com.pluralsight;

public class App {
    public static void main(String[] args) {
        System.getenv("DB_PASSWORD");

        System.out.println("DB_PASSWORD set: " + (System.getenv("DB_PASSWORD") != null));
    }
}
