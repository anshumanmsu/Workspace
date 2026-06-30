package com.kodewala.stream.practice1;

import java.util.Set;

public class FindNoGreaterThan50 {
	public static void main(String[] args) {
		Set<Integer> num=Set.of(3,67,99,69,90,24,21,12);
		num.stream().filter(n->n>50).forEach(number->System.out.println(number));
	}

}
