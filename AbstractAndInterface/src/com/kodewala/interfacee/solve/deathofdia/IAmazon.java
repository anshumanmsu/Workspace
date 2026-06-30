package com.kodewala.interfacee.solve.deathofdia;

public interface IAmazon {
	default void pay()
	{
		System.out.println("IAmazon.pay()");
	}

}
