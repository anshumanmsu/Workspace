package com.kodewala.stream.work.internally;

import java.util.Arrays;
import java.util.List;

public class SortinginStreams {
	public static void main(String[] args) {
		List<Integer> input=Arrays.asList(7,4,1,9,7,55,22,0);
		
		//Ascending order.........//
		System.out.println("Ascending order");
		input.stream().sorted().forEach(i->System.out.println(i));
		
		//Descending order
		
		System.out.println("Descending");
		input.stream().sorted((a,b)->b-a).forEach(i->System.out.println(i));
		
		
		
	}

}
