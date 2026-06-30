package com.kodewala.stream.work.internally;

import java.util.Arrays;
import java.util.List;

public class SumOfOddNo {
	public static void main(String[] args) {
		List<Integer> list=Arrays.asList(1,2,3,4,5,6,7,8);
		int sum=list.stream().filter(n->n%2!=0).reduce(0, (a,b)->a+b);
		System.out.println(sum);
	}

}
