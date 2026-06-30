package com.kodewala.inface;

public class SBI implements IBanking{
	@Override
	public void pay()
	{
		System.out.println("SBI.pay()");
	}
	@Override
	public void settle()
	{
		System.out.println("SBI.settle()");
	}
	@Override
	public void payee()
	{
		System.out.println("SBI.payee()");
	}
	@Override
	public void modifyPayee()
	{
		System.out.println("SBI.modifyPayee()");
	}

}
