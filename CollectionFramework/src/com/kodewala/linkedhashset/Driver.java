package com.kodewala.linkedhashset;

import java.util.LinkedHashSet;

public class Driver {
	public static void main(String[] args) {
		   LinkedHashSet<String> set = new LinkedHashSet<>();

	        set.add("BLR");
	        set.add("chennai");
	        set.add("delhi");
	        set.add("Ahmedabad");
	        set.add("Hyderabad");
	        set.add("Amritsar");
	        System.out.println(set);
	        
	        for(String element: set) {
	        	if(element.startsWith("A")) {
	        		System.out.println(element);
	        		
	        	}
	        }

	}

}
