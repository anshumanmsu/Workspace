package com.kodewala.stream.practice1;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SortAscending {
	public static void main(String[] args) {
		List<Integer> nums=Arrays.asList(89,21,45,78,900,8,76,69);
		List<Integer> output=nums.stream().sorted((a,b)->a-b).collect(Collectors.toList());
		System.out.println(output);
	}

}
