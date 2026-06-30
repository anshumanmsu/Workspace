package com.kodewala.stream.work.internally;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupingBy {
	public static void main(String[] args) {
		List<String> list=Arrays.asList("Banglore","Chennai","Kolkata","Delhi","Noida");
		
 Map<Integer,List<String>>output=list.stream().filter(w->w.length()>6).collect(Collectors.groupingBy(w->w.length()));
	System.out.println(output);
	}

}
