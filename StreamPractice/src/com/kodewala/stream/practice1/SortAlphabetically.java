package com.kodewala.stream.practice1;

import java.util.Set;

public class SortAlphabetically {
	public static void main(String[] args) {
		Set<String> names=Set.of("Rahul","Anshuman","Vikas","Amit");
		
		names.stream().sorted((a,b)->a.compareTo(b)).forEach(name->System.out.println(name));//direct sorted also can be used.....
	}

}
