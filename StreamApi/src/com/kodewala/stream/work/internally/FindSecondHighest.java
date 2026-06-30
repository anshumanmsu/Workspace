package com.kodewala.stream.work.internally;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FindSecondHighest {
	public static void main(String[] args) {
		List<Integer> input=Arrays.asList(900,15000,12000,13000,11000,10000,13000);
		
		//find 2 highest salary
		//remove duplicate--->sort--->skip--->find first
		
		Optional<Integer> optional=input.stream().distinct().sorted((a,b)->b-a).skip(1).findFirst();
		
		System.out.println(optional.get());
	}

}
