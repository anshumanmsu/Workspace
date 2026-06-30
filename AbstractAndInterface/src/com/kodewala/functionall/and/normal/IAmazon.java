package com.kodewala.functionall.and.normal;

public interface IAmazon {
	void pay();

}

interface IFlipkart extends IAmazon{
	void settle();
}

