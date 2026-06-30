package com.kodewala.inheritance.overriding;

//1. The Parent Response
class GenericResponse {
 String message;

 GenericResponse(String message) {
     this.message = message;
 }
}

//2. The Child Response
class UPIResponse extends GenericResponse {
 String code;

 UPIResponse(String message, String code) {
     super(message);
     this.code = code;
 }
}

//3. The Parent Service
class PaymentSystem {
 public GenericResponse doPayment(String accNo, int amount, String note) {
     System.out.println("Processing standard payment...");
     return new GenericResponse("Payment Initiated");
 }
}

//4. The Child Service (Using Covariant Return Type!)
class UPI extends PaymentSystem {
 
 @Override
 public UPIResponse doPayment(String accNo, int amount, String note) {
     System.out.println("Processing UPI payment...");
     
     // Notice we are returning UPIResponse, not GenericResponse!
     return new UPIResponse("UPI Payment Successful", "200"); 
 }
}

//5. The Driver (To test it)
public class Covariant {
 public static void main(String[] args) {
     
     UPI paytm = new UPI();
     
     // THE MAGIC OF COVARIANT RETURNS: 
     // We don't need to cast the result! Java knows it's a UPIResponse.
     UPIResponse response = paytm.doPayment("9876543210", 500, "Dinner");
     
     System.out.println("Status Message: " + response.message);
     System.out.println("Status Code: " + response.code);
 }
}