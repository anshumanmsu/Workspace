package com.kodewala.arr.listt;



import java.util.ArrayList;

public class RemoveDollarProduct {
    public static void main(String[] args) {

        ArrayList<String> products = new ArrayList<>();

        products.add("Apple");
        products.add("$Samsung");
        products.add("Nokia");
        products.add("Lenovo");
        products.add("Dell");
        products.add("$HP");
        products.add("Asus");
        products.add("Acer");

        System.out.println("Before Removal:");
        for (String product : products) {
            System.out.println(product);
        }

        // Remove products starting with $
        ArrayList<String> removeList = new ArrayList<>();

        for (String product : products) {
            if (product.startsWith("$")) {
                removeList.add(product);
            }
        }

        products.removeAll(removeList);

        System.out.println("\nAfter Removal:");
        for (String product : products) {
            System.out.println(product);
        }
    }
}
