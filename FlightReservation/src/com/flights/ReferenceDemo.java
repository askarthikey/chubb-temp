package com.flights;

public class ReferenceDemo {
    public static void main(String[] args) {

        Passenger p1 = new Passenger(101, "Rahul", 25, "India");

        Passenger p2 = p1;

        p2.fullName = "Apoorva";

        System.out.println(p1.fullName);

        Passenger p3 = new Passenger(102, "John", 30, "USA");

        System.out.println(p1 == p2);
        System.out.println(p1 == p3);

        p1 = null;

        System.out.println(p2.fullName);

        p2 = null;

        // Original object is now eligible for garbage collection.

        Passenger p4 = new Passenger(103, "Kiran", 28, "India");

        Flight f1 = new Flight(
            "SR101", "Hyderabad", "Delhi",
            "Economy", 5000, 50
        );

        Reservation r1 = new Reservation(
            1001, p4, f1, "Confirmed"
        );

        p4 = null;

        System.out.println(r1.passenger.fullName);
    }
}
