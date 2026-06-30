package com.kodewala.stream.practice1;

import java.util.Arrays;
import java.util.List;

public class FindEvenNumbers {
	public static void main(String[] args) {
		List<Integer> nums=Arrays.asList(3,12,22,45,69,96,90,54);
		
		nums.stream().filter(n->n%2==0).forEach(num->System.out.println(num));
	}

}
