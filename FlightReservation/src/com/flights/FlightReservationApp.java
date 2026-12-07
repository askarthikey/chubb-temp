package com.flights;

import java.util.Scanner;

public class FlightReservationApp {

    static void displayPassengers(Passenger[] passengers) {

        System.out.println("\n----- PASSENGERS -----");

        for (int i = 0; i < passengers.length; i++) {

            if (passengers[i] != null) {
                System.out.println(
                    (i + 1) + ". " +
                    passengers[i].fullName
                );
            }
        }
    }

    static void displayFlights(Flight[] flights) {

        System.out.println("\n----- FLIGHTS -----");

        for (int i = 0; i < flights.length; i++) {

            if (flights[i] != null) {

                System.out.println(
                    (i + 1) + ". " +
                    flights[i].flightNumber + " | " +
                    flights[i].origin + " -> " +
                    flights[i].destination +
                    " | Seats: " + flights[i].availableSeats
                );
            }
        }
    }

    static boolean validateSelection(int choice, Object[] arr) {

        return choice >= 1 &&
               choice <= arr.length &&
               arr[choice - 1] != null;
    }

    static int getAvailableReservationSlot(Reservation[] reservations) {

        for (int i = 0; i < reservations.length; i++) {

            if (reservations[i] == null) {
                return i;
            }
        }

        return -1;
    }

    static void bookReservation(
        Passenger[] passengers,
        Flight[] flights,
        Reservation[] reservations,
        int pChoice,
        int fChoice,
        int baggage,
        boolean promo,
        int reservationId,
        FareCalculator fc
    ) {

        if (!validateSelection(pChoice, passengers)) {
            System.out.println("Invalid passenger selection");
            return;
        }

        if (!validateSelection(fChoice, flights)) {
            System.out.println("Invalid flight selection");
            return;
        }

        if (baggage < 0) {
            System.out.println("Invalid baggage count");
            return;
        }

        Passenger p = passengers[pChoice - 1];

        Flight f = flights[fChoice - 1];

        if (!f.hasAvailableSeats()) {
            System.out.println("Flight is full");
            return;
        }

        int slot = getAvailableReservationSlot(reservations);

        if (slot == -1) {
            System.out.println("Reservation storage is full");
            return;
        }

        double baseFare = fc.getBaseFare(f.cabinClass);

        if (baseFare < 0) {
            System.out.println("Invalid cabin class");
            return;
        }

        double total = fc.calculateTotalFare(
            baseFare, baggage, promo
        );

        if (total < 0) {
            System.out.println("Invalid fare");
            return;
        }

        // Create reservation using existing objects.

        Reservation r = new Reservation(
            reservationId, p, f, "Confirmed"
        );

        r.totalFare = total;

        // Store reservation.

        reservations[slot] = r;

        // Update available seats.

        f.availableSeats--;

        // Update confirmed reservation count.

        Reservation.confirmedReservationCount++;

        // Display confirmation.

        System.out.println("\nBOOKING SUCCESSFUL!");

        r.displayReservationDetails();

        System.out.println(
            "Remaining Seats: " + f.availableSeats
        );
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AirlineConfig.displayAirlineDetails();

        Passenger[] passengers = new Passenger[5];

        passengers[0] = new Passenger(
            101, "Rahul", 25, "India"
        );

        passengers[1] = new Passenger(
            102, "Apoorva", 21, "India"
        );

        passengers[2] = new Passenger(
            103, "John", 30, "USA"
        );

        Flight[] flights = new Flight[4];

        flights[0] = new Flight(
            "SR101", "Hyderabad", "Delhi",
            "Economy", 5000, 2
        );

        flights[1] = new Flight(
            "SR102", "Mumbai", "Bangalore",
            "Business", 15000, 3
        );

        Reservation[] reservations = new Reservation[10];

        FareCalculator fc = new FareCalculator();

        int reservationId = 1001;

        while (true) {

            displayPassengers(passengers);

            displayFlights(flights);

            System.out.print("\nSelect passenger (0 to exit): ");
            int pChoice = sc.nextInt();

            if (pChoice == 0) {
                break;
            }

            System.out.print("Select flight: ");
            int fChoice = sc.nextInt();

            System.out.print("Enter baggage count: ");
            int baggage = sc.nextInt();

            System.out.print("Promotion available (true/false): ");
            boolean promo = sc.nextBoolean();

            bookReservation(
                passengers,
                flights,
                reservations,
                pChoice,
                fChoice,
                baggage,
                promo,
                reservationId,
                fc
            );

            // Increment ID only after successful booking.

            if (Reservation.confirmedReservationCount ==
                reservationId - 1000) {

                reservationId++;
            }

            Reservation.displayConfirmedReservationCount();
        }

        System.out.println("\n----- ALL RESERVATIONS -----");

        for (int i = 0; i < reservations.length; i++) {

            if (reservations[i] != null) {
                reservations[i].displayReservationDetails();
            }
        }

        Reservation.displayReservationObjectCount();

        Reservation.displayConfirmedReservationCount();

        sc.close();
    }
}