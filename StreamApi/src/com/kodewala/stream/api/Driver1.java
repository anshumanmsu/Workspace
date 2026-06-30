package com.kodewala.stream.api;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Driver1 {
	public static void main(String[] args) {
		List<String> brand = Arrays.asList("samsung","bosch","lg","sony","apple","nokia","micromax","asus");
		
		// Task: find brands starting with "s" AND convert those to uppercase.	
		
		List<String> processedBrands = brand.stream()
				.filter(b -> b.startsWith("s"))      // Station 1: The Inspector
				.map(word -> word.toUpperCase())     // Station 2: The Painter
				.collect(Collectors.toList());       // Station 3: The Packing Crate
		
		System.out.println("processed brands " + processedBrands);
	}
}