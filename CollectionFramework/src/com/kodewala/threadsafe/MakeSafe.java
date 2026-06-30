package com.kodewala.threadsafe;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MakeSafe {
	public static void main(String[] args) {
		Map<String,String> products=new HashMap<>();
		products.put("Apple", "Iphone16");
		products.put("samsung", "S20");
		
		System.out.println(products);
		
		Map<String,String> newProducts=Collections.synchronizedMap(products);
		newProducts.put("Nokia", "lumia");
		
		System.out.println(newProducts);//just wraps the existing products map..
		
		Map<String,String> concurrentProducts=new ConcurrentHashMap<String,String>(1000);//Create internal storage sized roughly for 1000 entries.
		concurrentProducts.put("BLR", "test");
		System.out.println(concurrentProducts);
		
	}

}
