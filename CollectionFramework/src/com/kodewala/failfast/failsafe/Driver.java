package com.kodewala.failfast.failsafe;

import java.util.HashSet;
import java.util.Iterator;

public class Driver {
	public static void main(String args[]) {
		HashSet<String> products=new HashSet<>();
		products.add("Apple");
		products.add("#samsung");
		products.add("vivo");
		products.add("oppo");
		products.add("oneplus");
		
	    for(String element : products) {
	    	if(element.startsWith("#")) {
	    		products.remove(element);
	    		
	    		
	    	}
	    }
		
	}

}
