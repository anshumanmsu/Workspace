package com.kodewala.methodplaying;

public class WeatherApp {
	
    // Machine 1: Calculates and returns the math (Added 'static')
    public static double convertFahranheitToCelsius(double fahrenheit) {
        double temperature = (fahrenheit - 32) * 5 / 9;
        return temperature; 
    }

    // Machine 2: Just prints a scary warning on the screen
    public static void printTornadoWarning() {
        System.out.println("🚨 RED ALERT: TORNADO WARNING IN YOUR AREA! 🚨");
    }

    // Machine 3: Sends an email to the user
    public static void sendDailyForecastEmail(String mail) {
        System.out.println("Sending daily weather email to: " + mail);
    }
	
    public static void main(String[] args) {
        // 1. Let's test the tornado warning
        WeatherApp.printTornadoWarning();
        
        // 2. Let's test the math. We have to CATCH the returned number in a new bucket!
        double myCelsiusTemp = convertFahranheitToCelsius(98.6);
        System.out.println("The converted temperature is: " + myCelsiusTemp);
        
        // 3. Let's test the email
        sendDailyForecastEmail("student@java.com");
    }
}