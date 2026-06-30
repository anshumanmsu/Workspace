package com.kodewala.stream.work.internally;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class ThirdHighest {
	public static void main(String[] args) {
		List<Integer> list=Arrays.asList(2389,890,765,567,90,2345,4,6);
		
		Optional<Integer> optional=list.stream().filter(n->n%2==0).sorted((a,b)->b-a).skip(2).findFirst();
		System.out.println(optional.get());
	}

}
