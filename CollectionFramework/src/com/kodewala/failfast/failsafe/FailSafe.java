package com.kodewala.failfast.failsafe;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class FailSafe {
	public static void main(String[] args) {
		List<String> products=new CopyOnWriteArrayList<>();
		products.add("apple");
		products.add("samsung");
		products.add("lg");
		products.add("something");
		
		Iterator<String> itr=products.iterator();
		while(itr.hasNext()) {
			String element=(String) itr.next();
			products.remove("samsung");		
			System.out.println("removing the junk element");
			
		}
		System.out.println(products); 
	}

}
