package com.kodewala.lambdaa.expressions;

public class SquareResult {
	public static void main(String[] args) {
		ISquare obj= (a) ->a*a;
		
		int result=obj.getSquare(5);
		System.out.println(result);
	}

}
