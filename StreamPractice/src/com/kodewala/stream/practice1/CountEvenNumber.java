package com.kodewala.stream.practice1;

import java.util.Set;

public class CountEvenNumber {
	public static void main(String[] args) {
		Set<Integer> nums=Set.of(23,45,56,66,78,98,53,6);
		
		long evenNumber=nums.stream().filter(n->n%2==0).count();
		System.out.println(evenNumber);
		
	}

}
