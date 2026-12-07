package com.flights;

public class Flight {

    String flightNumber;
    String origin;
    String destination;
    String cabinClass;
    double baseFare;
    int availableSeats;

    Flight(String flightNumber, String origin,
           String destination, String cabinClass,
           double baseFare, int availableSeats) {

        this.flightNumber = flightNumber;
        this.origin = origin;
        this.destination = destination;
        this.cabinClass = cabinClass;
        this.baseFare = baseFare;
        this.availableSeats = availableSeats;
    }

    boolean hasAvailableSeats() {
        return availableSeats > 0;
    }

    void displayFlightDetails() {

        System.out.println("Flight: " + flightNumber);
        System.out.println("Origin: " + origin);
        System.out.println("Destination: " + destination);
        System.out.println("Cabin: " + cabinClass);
        System.out.println("Base Fare: " + baseFare);
        System.out.println("Available Seats: " + availableSeats);
        System.out.println();
    }
}