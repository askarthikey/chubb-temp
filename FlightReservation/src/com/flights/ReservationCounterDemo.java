package com.flights;

public class ReservationCounterDemo {
    public static void main(String[] args) {

        Passenger p1 = new Passenger(101, "Rahul", 25, "India");

        Flight f1 = new Flight(
            "SR101", "Hyderabad", "Delhi",
            "Economy", 5000, 50
        );

        Reservation r1 = new Reservation(1, p1, f1, "Confirmed");
        Reservation r2 = new Reservation(2, p1, f1, "Pending");
        Reservation r3 = new Reservation(3, p1, f1, "Cancelled");

        Reservation.displayReservationObjectCount();
    }
}