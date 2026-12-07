package com.flights;

public class AirlineDemo {
    public static void main(String[] args) {

        AirlineConfig.displayAirlineDetails();

        Passenger p1 = new Passenger(101, "Rahul", 25, "India");
        Passenger p2 = new Passenger(102, "Apoorva", 21, "India");

        p1.displayPassengerDetails();
        p2.displayPassengerDetails();
    }
}
