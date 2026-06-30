package com.kodewala.stream.practice1;

import java.util.List;

public class RemoveDuplicate {
	public static void main(String args[]) {
		List<Integer> list=List.of(23,45,65,69,98,90,23,45,65,69,98,90);
		list.stream().distinct().forEach(total->System.out.println(total));
	}

}
