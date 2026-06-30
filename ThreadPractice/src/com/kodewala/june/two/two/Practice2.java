package com.kodewala.june.two.two;

class PrintOdd extends Thread{
	@Override
	public void run() {
		for(int i=1;i<20;i+=2) {
			System.out.println(i);
		}
		
	}
}
class PrintEven extends Thread{
	@Override
	public void run() {
		for(int i=0;i<20;i+=2) {
			System.out.println(i);
		}
	}
}


public class Practice2 {
	public static void main(String[] args) {
		PrintOdd printodd=new PrintOdd();
		printodd.start();
		
		PrintEven printeven=new PrintEven();
		printeven.start();
		
	}
	

}
