package com.kodewala.inface;

 interface IBanking {//100% abstract
	public abstract void pay();
	public abstract void settle();
	abstract void payee();
	abstract void modifyPayee();//By default all the methods in interface are public and abstract...
	
}
 public class Banking
{
	public static void main(String[] args) {
		IBanking ibanking=new SBI();
		ibanking.pay();
		ibanking.settle();
		ibanking.payee();
	}
}