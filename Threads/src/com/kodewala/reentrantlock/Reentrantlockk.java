package com.kodewala.reentrantlock;


import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

class SBIAccount
{
	private int balance = 1000;
	ReentrantLock reentrantLock = new ReentrantLock();

	public void withdraw(int amount) throws InterruptedException
	{
		System.out.println(Thread.currentThread().getName() + "Some other logic.....50 lines....");

		boolean lockStatus = reentrantLock.tryLock(2000, TimeUnit.MILLISECONDS); // synchronization started --> t1

		System.out.println("SBIAccount.withdraw(anshu) " + lockStatus);
		// reentrantLock.lock();
		if (balance >= amount)
		{
			System.out.println(Thread.currentThread().getName() + " is withdrawing " + amount);

			try
			{
				this.wait(5000); // it will release the lock and moves to waiting state
			} catch (InterruptedException e)
			{
				e.printStackTrace();
			}

			balance = balance - amount;

			System.out.println(
					Thread.currentThread().getName() + " completed withdrawal. Remaining Balance = " + balance);
		} else
		{
			System.out.println(Thread.currentThread().getName() + " Insufficient Balance");
		}
		// reentrantLock.unlock();
	}

	public int getBalance()
	{
		return balance;
	}

}

class Customer extends Thread
{
	private SBIAccount account;

	public Customer(SBIAccount account, String name)
	{
		super(name);
		this.account = account;
	}

	@Override
	public void run()
	{
		try
		{
			account.withdraw(800);
		} catch (InterruptedException e)
		{

			e.printStackTrace();
		}
	}
}

public class Reentrantlockk
{
	public static void main(String[] args) throws InterruptedException

	{
		SBIAccount account = new SBIAccount(); // shared objects belongs to Sultan

		System.out.println("Anshuman Init Balance = " + account.getBalance());

		Customer c1 = new Customer(account, "Anshuman is doing PhonePay");
		Customer c2 = new Customer(account, "Alok is doing Gpay");

		c1.start();
		c2.start();

		c1.join();
		c2.join();

		System.out.println("Final Balance = " + account.getBalance());
	}
}