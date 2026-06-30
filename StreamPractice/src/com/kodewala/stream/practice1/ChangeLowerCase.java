package com.kodewala.stream.practice1;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ChangeLowerCase {
	public static void main(String args[]) {
		List<String> names = Arrays.asList("ANSHUMAN", "RAHUL", "AMIT", "VIKAS");
		
		List<String> newNames=names.stream().map(w->w.toLowerCase()).collect(Collectors.toList());
		System.out.println(newNames);
	}

}
