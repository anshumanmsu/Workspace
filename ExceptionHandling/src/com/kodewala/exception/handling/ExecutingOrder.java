package com.kodewala.exception.handling;

public class ExecutingOrder {
	public static void main(String[] args) {
		try {
			String name=null;
			System.out.println(name.length());
			
			
			int num=20/0;
			System.out.println(num);
		
		}
		catch(NullPointerException e){
			e.printStackTrace();
			System.out.println("printed null pointer exception ");
			
		}
		catch(Exception e) {
			e.printStackTrace();
			System.out.println("printed arithmetic then as Exception will be in last");
		}
	}
}
