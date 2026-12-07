package com.flights;

public class AirlineConfig {

    static String airlineName;
    static String supportNumber;
    static int bookingFee;

    static {

        airlineName = "SkyRoute Airlines";
        supportNumber = "1800-123-456";
        bookingFee = 250;

        System.out.println("Airline Configuration Initialized");
    }

    static void displayAirlineDetails() {

        System.out.println("Airline: " + airlineName);
        System.out.println("Support: " + supportNumber);
        System.out.println("Booking Fee: " + bookingFee);
    }
}
