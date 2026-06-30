package com.kodewala.stream.work.internally;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Driver {
	public static void main(String[] args) {
		//Find names starting with A and convert to lower case.....
		
		
		List<String> input=Arrays.asList("Banglore","Chennai","Hyderabad","Ahmedabad","Delhi","Mysore");
		
		input.stream().filter(w->w.startsWith("A")).map(w->w.toLowerCase());
		//This will not do anything...(intermediate o/p are lazy they wont execute)
		
		
		List<String> output=input.stream().filter(w->w.startsWith("A")).map(w->w.toLowerCase()).collect(Collectors.toList());
		//terminal operation is called 
		
		System.out.println(output);
		
		long output1=input.stream().filter(w->w.startsWith("A")).map(w->w.toLowerCase()).count();
		
		System.out.println(output1);//count is terminal operation....
			
	}

}
