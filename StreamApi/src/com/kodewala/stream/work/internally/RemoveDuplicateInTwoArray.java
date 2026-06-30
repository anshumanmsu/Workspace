package com.kodewala.stream.work.internally;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class RemoveDuplicateInTwoArray {
	public static void main(String[] args) {
		List<Integer> list1=Arrays.asList(1,2,2,3,4,4,5);
		List<Integer>list2=Arrays.asList(2,2,3,4,4,5,6,7);
		
		Stream.concat(list1.stream(),list2.stream()).distinct().forEach(w->System.out.println(w));
		
	}

}
