package com.kodewala.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MultiplyByEvenNo {
    public static void main(String args[]) {
        List<Integer> list = Arrays.asList(2, 3, 4, 5, 7, 8, 90, 24, 24, 6, 78, 3, 23);
        
        List<Integer> output = list.stream()
            // 1. Quality Control: Keep only the even numbers .filter(i -> i % 2 == 0) 
            
            // 2. Transformer: Multiply those remaining even numbers by 10
            .map(i -> i * 10)        
            
            // 3. Pack them into a brand new final list
            .collect(Collectors.toList()); 

        System.out.println("Original list: " + list);
        System.out.println("Processed list: " + output);
    }
}