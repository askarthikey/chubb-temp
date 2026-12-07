package com.flights;

public class Passenger {

    int passengerId;
    String fullName;
    int age;
    String passportCountry;

    Passenger(int passengerId, String fullName,
              int age, String passportCountry) {

        this.passengerId = passengerId;
        this.fullName = fullName;
        this.age = age;
        this.passportCountry = passportCountry;
    }

    void displayPassengerDetails() {

        System.out.println("Passenger ID: " + passengerId);
        System.out.println("Name: " + fullName);
        System.out.println("Age: " + age);
        System.out.println("Passport Country: " + passportCountry);
        System.out.println();
    }
}