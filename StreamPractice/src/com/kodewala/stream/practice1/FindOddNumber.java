package com.kodewala.stream.practice1;

import java.util.Arrays;
import java.util.List;

public class FindOddNumber {
	public static void main(String[] args) {
		List<Integer> num=Arrays.asList(5,9,88,69,96,56,3,21,55);
		num.stream().filter(n->n%2!=0).forEach(oddNumbers->System.out.println(oddNumbers));
		
		
	}
		
		
		
	}


