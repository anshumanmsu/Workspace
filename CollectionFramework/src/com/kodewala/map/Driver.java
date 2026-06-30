package com.kodewala.map;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Driver {
	public static void main(String args[]) {
		Map<String,String> stateAndCity=new HashMap<>();
		
	
		
		//How does hashmap works internally and how does put method works..Both are same qus asked in interview...
		
		stateAndCity.put("Karnataka", "Bangalore");
		stateAndCity.put("Maharashtra", "Mumbai");
		stateAndCity.put("Tamilnadu", "Chennai");
		stateAndCity.put("Gujrat", "Ahmedabad");
		stateAndCity.put("Karnataka", "Bengaluru");//map puts updated value it will print karnataka bengaluru in final..
		
		System.out.println(stateAndCity.get("Karnataka"));//O(1)
		
		
		Set<Entry<String,String>> entrySet=stateAndCity.entrySet();//convert map to set of entries...
		
		//convert the entry set to iterator
		Iterator<Entry<String,String>> itr1=entrySet.iterator();
		
		while(itr1.hasNext()) {
			Entry<String,String> entry=itr1.next();
			System.out.println(entry.getKey() + " and " + entry.getValue());
			
		}
		
		//Only diffrence b/w map and set is map dont have iterator...
		
	}

}
