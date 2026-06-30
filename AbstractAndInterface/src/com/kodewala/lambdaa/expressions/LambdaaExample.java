package com.kodewala.lambdaa.expressions;




@FunctionalInterface
interface StringOperation {
 // Takes a String as input, returns a String as output
 String convert(String text); 
}

public class LambdaaExample {
 public static void main(String[] args) {
     
     StringOperation makeUpper = (text) -> text.toUpperCase();
     
     
     String myWord = "kodewala ";
     String result = makeUpper.convert(myWord);
     
     System.out.println("Original: " + myWord);
     System.out.println("Uppercase: " + result);
 }
}