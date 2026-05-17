package com.pradhumn.HashMap;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello from hashmap folder!");
        HashMap<Integer, String> mp = new HashMap<>();
        mp.put(1, "One");
        mp.put(2, "Two");
        mp.put(3, "Three");
        
        System.out.println("Value of 1 is " + mp.get(1));
        mp.deleteKey(1);
        System.out.println("Value of 1 after " + mp.get(1));
        mp.put(1, "One");

        for(Integer i: mp.getKeySet()) {
            System.out.println("Key : " + i + " Value : " + mp.get(i));
        }
    }
}
