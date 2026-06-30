package com.kodewala.stream.practice1;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class LengthGreaterThan5 {
	public static void main(String[] args) {
		List<String> names=Arrays.asList("Anshuman","Sultan","Ritesh","Durga","Modi");
		
		List<String> newNames=names.stream().filter(w->w.length()>5).collect(Collectors.toList());
		System.out.println(newNames);
	}
	

}
