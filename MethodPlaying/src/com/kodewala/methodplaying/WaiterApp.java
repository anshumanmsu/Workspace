package com.kodewala.methodplaying;


class MathHelper {

    public static double calculateTip(double billAmount, double tipPercentage) {
        double tipAmount = (billAmount * tipPercentage) / 100;
        return tipAmount;
    }
}


public class WaiterApp {

    public static void main(String[] args) {

        double billAmount = Double.parseDouble(args[0]);
        double tipPercentage = Double.parseDouble(args[1]);

        double tip = MathHelper.calculateTip(billAmount, tipPercentage);

        System.out.println("You should leave a tip of $" + tip);
    }
}


