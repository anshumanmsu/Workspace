package com.kodewala.whyabstract;

abstract class PaymentSystem {
    // Abstract methods act as a contract. No body {} is allowed here.
    public abstract void Pay();
    public abstract void doKYC(); 
}

class HDFC extends PaymentSystem {
    @Override
    public void Pay() {
        System.out.println("HDFC.Pay() - Processing via HDFC Gateway");
    }
    
    @Override
    public void doKYC() {
        System.out.println("HDFC.doKYC() - Verifying PAN and Aadhaar");
    }
}

// Let's add a second bank to see the magic of abstraction
class SBI extends PaymentSystem {
    @Override
    public void Pay() {
        System.out.println("SBI.Pay() - Processing via SBI YONO Gateway");
    }

    @Override
    public void doKYC() {
        System.out.println("SBI.doKYC() - Verifying via branch biometric");
    }
}

public class WhyAbstract {
    public static void main(String[] args) {
        
        // 1. You CANNOT create an object of an abstract class. 
        // PaymentSystem ps = new PaymentSystem(); // This will throw a compilation error!

        // 2. You CAN use it as a reference type (Polymorphism)
        PaymentSystem activeBank = new HDFC();
        
        System.out.println("--- Starting HDFC Transaction ---");
        activeBank.doKYC();
        activeBank.Pay();

        // 3. Swapping implementations is seamless
        System.out.println("\n--- Switching to SBI ---");
        activeBank = new SBI(); 
        activeBank.doKYC();
        activeBank.Pay();
    }
}