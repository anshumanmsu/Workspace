package com.kodewala.stream.practice1;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindNamesStartWithA {
	public static void main(String[] args) {
		List<String> names=Arrays.asList("Anshuman", "Rahul", "Amit", "Vikas", "Ajay","Anshuman", "Rahul", "Amit", "Vikas", "Ajay");
		
		List<String> output= names.stream().distinct().filter(w->w.startsWith("A")).collect(Collectors.toList());
		System.out.println(output);
	}

}
