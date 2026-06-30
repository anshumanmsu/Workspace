package com.kodewala.stream.api;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Driver {
    public static void main(String[] args) {

        // Source collection
        List<String> brand = Arrays.asList(
                "samsung", "sony", "bosch", "apple",
                "lg", "nokia", "micromax", "realme");

        System.out.println("Input : " + brand);

        // Create a stream from the collection
        Stream<String> stream = brand.stream();

        // Intermediate operation:
        // Convert each brand name to uppercase
        Stream<String> upperCaseStream =
                stream.map(word -> word.toUpperCase());

        // Terminal operation:
        // Collect the processed elements into a List
        List<String> processedBrands =
                upperCaseStream.collect(Collectors.toList());

        System.out.println("Processed : " + processedBrands);
    }
}