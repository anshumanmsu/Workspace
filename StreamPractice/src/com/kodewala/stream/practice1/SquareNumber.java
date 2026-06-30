package com.kodewala.stream.practice1;

import java.util.Arrays;
import java.util.List;

public class SquareNumber {
	public static void main(String[] args) {
		List<Integer> nums=Arrays.asList(2,69,78,5,23,89);
		
		nums.stream().map(n->n*n).forEach(squareNumbers->System.out.println(squareNumbers));
	}

}
