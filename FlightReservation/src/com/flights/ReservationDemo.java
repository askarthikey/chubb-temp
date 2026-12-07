package com.flights;

public class ReservationDemo {
    public static void main(String[] args) {

        Passenger p1 = new Passenger(101, "Rahul", 25, "India");

        Flight f1 = new Flight(
            "SR101", "Hyderabad", "Delhi",
            "Economy", 5000, 50
        );

        Reservation r1 = new Reservation(
            1001, p1, f1, "Confirmed"
        );

        r1.displayReservationDetails();
    }
}
