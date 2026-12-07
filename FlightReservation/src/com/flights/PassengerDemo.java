package com.flights;

public class PassengerDemo {
    public static void main(String[] args) {

        Passenger p1 = new Passenger(101, "Rahul Sharma", 25, "India");
        Passenger p2 = new Passenger(102, "Apoorva Sai", 21, "India");
        Passenger p3 = new Passenger(103, "John Smith", 30, "USA");

        p1.displayPassengerDetails();
        p2.displayPassengerDetails();
        p3.displayPassengerDetails();
    }
}
