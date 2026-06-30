package com.kodewala.map;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Driver0 {
	public static void main(String[] args) {
		HashSet<String> product=new HashSet<>();
		product.add("Apple");
		product.add("Samsung");
		product.add("Nokia");
		
		System.out.println("Driver0.main()" +product);
		
		
		//--------//
		Map<String,String> stateAndCity=new HashMap<>();
		stateAndCity.put("Karnataka", "Banglore");
		stateAndCity.put("Maharashtra", "Mumbai");
		stateAndCity.put("Tamilnadu", "Chennai");
		stateAndCity.put("Telangana", "Hyderabad");
		stateAndCity.put( "Gujrat","Ahmedabad" );
		stateAndCity.put("Gujrat", "Ahmedabad");
		
		System.out.println(stateAndCity.get("Telangana"));//O(1)
		
		//how does hashmap works internally or how put method works...
		
		System.out.println(stateAndCity);
	
		
		
	}

}
