package com.kodewala.stream.practice1;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FindFirst {
	public static void main(String[] args) {
		List<Integer>list=Arrays.asList(100,200,300,400);
		
		list.stream().findFirst();
		Optional<Integer>op=list.stream().findFirst();
		System.out.println(op.get());//use optional when u know there is possibility of not finding anything...
		
	}

}
