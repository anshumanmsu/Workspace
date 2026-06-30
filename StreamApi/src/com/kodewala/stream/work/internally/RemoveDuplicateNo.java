package com.kodewala.stream.work.internally;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicateNo {
	public static void main(String[] args) {
		List<Integer> input=Arrays.asList(4,4,5,5,5,6,7,7,9,9,3,3,5);
		
		
		
		//remove the duplicate...
		List<Integer> output=input.stream().distinct().collect(Collectors.toList());
		System.out.println(output);
	}

}
