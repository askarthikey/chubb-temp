package com.flights;

public class ArrayDemo {
    public static void main(String[] args) {

        Passenger[] passengers = new Passenger[5];

        Flight[] flights = new Flight[4];

        passengers[0] = new Passenger(101, "Rahul", 25, "India");
        passengers[1] = new Passenger(102, "Apoorva", 21, "India");
        passengers[2] = new Passenger(103, "John", 30, "USA");

        flights[0] = new Flight(
            "SR101", "Hyderabad", "Delhi",
            "Economy", 5000, 50
        );

        flights[1] = new Flight(
            "SR102", "Mumbai", "Bangalore",
            "Business", 15000, 20
        );

        System.out.println("----- PASSENGERS -----");

        for (int i = 0; i < passengers.length; i++) {

            if (passengers[i] != null) {
                System.out.println("Position: " + (i + 1));
                passengers[i].displayPassengerDetails();
            }
        }

        System.out.println("----- FLIGHTS -----");

        for (int i = 0; i < flights.length; i++) {

            if (flights[i] != null) {
                System.out.println("Position: " + (i + 1));
                flights[i].displayFlightDetails();
            }
        }

        int passengerChoice = 1;
        int flightChoice = 1;

        if (passengerChoice >= 1 &&
            passengerChoice <= passengers.length &&
            passengers[passengerChoice - 1] != null) {

            passengers[passengerChoice - 1].displayPassengerDetails();
        } else {
            System.out.println("Invalid passenger selection");
        }

        if (flightChoice >= 1 &&
            flightChoice <= flights.length &&
            flights[flightChoice - 1] != null) {

            flights[flightChoice - 1].displayFlightDetails();
        } else {
            System.out.println("Invalid flight selection");
        }
    }
}
