package com.kodewala.stream.work.internally;

import java.util.*;

public class FindTheMinimum {
    public static void main(String[] args) {
        // Create a list of integers
        List<Integer> list = Arrays.asList(5, 2, 9, 1, 7);

        // Use the stream to find the minimum value
        Optional<Integer> op = list.stream()
                                   .min((a, b) -> a - b);

        // Check if a value exists before printing it
        if (op.isPresent()) {
            System.out.println("The minimum value is: " + op.get());
        } else {
            System.out.println("The list is empty.");
        }
    }
}