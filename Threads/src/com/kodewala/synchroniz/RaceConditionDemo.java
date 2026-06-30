package com.kodewala.synchroniz;

class BankAccount{
	private int balance=1000;
	
	public synchronized void withdraw(int amount) {
		//System.out.println(Thread.currentThread().getName()+" 50 lines of code ");
		if(balance>=amount) {
			System.out.println(Thread.currentThread().getName() + " and withdrawing "+amount);
		
			try {
				Thread.sleep(5000);
			}
			catch(InterruptedException e) {
				e.printStackTrace();
			}
			balance=balance-amount;
			System.out.println(Thread.currentThread().getName() +" completed withdrawl. Balance = "+balance);
		}
		else
		{
			System.out.println(Thread.currentThread().getName() +" Insufficient Balance	");
		}
	}
	public int getBalance() {
		return balance;
	}
}

class Customer extends Thread{
	private BankAccount account;
	
	public Customer(BankAccount account,String name) {
		super(name);
		this.account=account;
		
	}
	@Override
	public void run() {
		account.withdraw(800);
	}
}

public class RaceConditionDemo {
	public static void main(String[] args) throws Exception {
		BankAccount account=new BankAccount();//shared account of anshuman
		System.out.println("Anshuman init Balance is "+account.getBalance());
		
		Customer t1=new Customer(account,"Anshuman is doing Phonepe");
		Customer t2=new Customer(account,"Anshuman's sister is doing gpay");
		
//		t1.setName("Thread1");
//		t2.setName("Thread2");
		t1.start();
		t2.start();
		
	   t1.join();
	   t2.join();
		
		System.out.println("Final Balance "+account.getBalance());
		
	}

}
