package com.flights;

public class Reservation {

    int reservationId;
    Passenger passenger;
    Flight flight;
    String reservationStatus;
    double totalFare;

    static int totalReservationObjects = 0;
    static int confirmedReservationCount = 0;

    Reservation(int reservationId, Passenger passenger,
                Flight flight, String reservationStatus) {

        this.reservationId = reservationId;
        this.passenger = passenger;
        this.flight = flight;
        this.reservationStatus = reservationStatus;

        totalReservationObjects++;
    }

    void displayReservationDetails() {

        System.out.println("\n----- RESERVATION DETAILS -----");

        System.out.println("Reservation ID: " + reservationId);
        System.out.println("Status: " + reservationStatus);
        System.out.println("Passenger: " + passenger.fullName);
        System.out.println("Flight: " + flight.flightNumber);

        System.out.println(
            "Route: " + flight.origin + " to " + flight.destination
        );

        System.out.println("Total Fare: Rs." + totalFare);
    }

    static void displayReservationObjectCount() {

        System.out.println(
            "Total Reservation Objects: " + totalReservationObjects
        );
    }

    static void displayConfirmedReservationCount() {

        System.out.println(
            "Confirmed Reservations: " + confirmedReservationCount
        );
    }
}