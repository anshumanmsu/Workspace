package com.kodewala.stream.practice1;

import java.util.Arrays;
import java.util.List;

public class SortDescending {
	public static void main(String[] args) {
		List<Integer> list=Arrays.asList(87,899,900,65,432,69,890,876);
		list.stream().sorted((a,b)->b-a).forEach(numbers->System.out.println(numbers));
	}

}
