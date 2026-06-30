package com.kodewala.linkeddlist;

import java.util.LinkedList;

public class Driver1 {

    public static void main(String[] args) {

        LinkedList<String> countries = new LinkedList<>();

        countries.add("India");
        countries.add("USA");
        countries.add("Japan");
        countries.add("Canada");
        countries.add("Australia");

        System.out.println(countries);
        
        countries.add(3,"China");
        
        System.out.println(countries);
    }
}