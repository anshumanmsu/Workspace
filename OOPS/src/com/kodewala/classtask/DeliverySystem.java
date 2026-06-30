package com.kodewala.classtask;

abstract class EcomDelivery {
    public abstract void cardDetails();
    public abstract void otp();
    public abstract void itemDetails();

    void deliveryPersonDetail() {
        System.out.println("Delivery person is Arjun");
    }
} 

class DeliveryDetails extends EcomDelivery {
    @Override
    public void cardDetails() {
        System.out.println("card number is 89877");
    }
    
    @Override
    public void otp() {
        System.out.println("otp is 9876");
    }
    
    @Override
    public void itemDetails() {
        System.out.println("Macbook");
    }
}

public class DeliverySystem {
    public static void main(String[] args) {
        EcomDelivery ecomdelivery = new DeliveryDetails();
        
        ecomdelivery.cardDetails();
        ecomdelivery.otp();
        ecomdelivery.itemDetails();
        ecomdelivery.deliveryPersonDetail();
    }
}