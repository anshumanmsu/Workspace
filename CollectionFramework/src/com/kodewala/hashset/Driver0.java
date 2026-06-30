package com.kodewala.hashset;

import java.util.HashSet;
import java.util.Set;

public class Driver0 {
	public static void main(String args[]) {
		Set<String> countries=new HashSet<String>();
		countries.add("Japan");
		countries.add("China");
		countries.add("USA");
		countries.add("Mongolia");
		countries.add("South Korea");
		countries.add("Japan");
		countries.add("China");
		countries.add("USA");
		countries.add("Mongolia");
		countries.add("South Korea");
		
		System.out.println(countries);
			
	}

}