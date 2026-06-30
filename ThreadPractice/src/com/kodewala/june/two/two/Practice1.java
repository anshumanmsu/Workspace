package com.kodewala.june.two.two;

class FromOneToTen extends Thread{
	@Override
	public void run()
	{
		System.out.println("Who is executing this thread STARTED :"+Thread.currentThread().getName());
		
		for(int i=1;i<=10;i++) {
			System.out.println(i+"    "+Thread.currentThread().getName());
		}
		
		System.out.println("Who is executing this thread ENDED :"+Thread.currentThread().getName());
	}
	
}

public class Practice1 {
	public static void main(String[] args) {
		System.out.println("Who is executing this thread STARTED :"+Thread.currentThread().getName());
	
		
		FromOneToTen f=new FromOneToTen();
		f.start();
		
		System.out.println("Who is executing this thread ENDED:"+Thread.currentThread().getName());
		
	}
	

}
