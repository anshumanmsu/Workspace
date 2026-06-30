package com.kodewala.stream.work.internally;

import java.util.Arrays;
import java.util.List;

public class Skip {
	public static void main(String[] args) {
		List<Integer> input=Arrays.asList(10,4,5,6,6,7,8);
		
		//1 and 2 no will be skipped....//
		input.stream().skip(2).forEach(n->System.out.println(n));
		
	}

}
