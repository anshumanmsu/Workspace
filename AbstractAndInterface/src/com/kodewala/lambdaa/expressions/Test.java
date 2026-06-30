package com.kodewala.lambdaa.expressions;

public class Test  { 
    public static void main(String[] args) {
        
       
        IOperation obj = (a, b) -> a * b;

        int result = obj.multiply(10, 10);

        System.out.println(result); 
    }
}