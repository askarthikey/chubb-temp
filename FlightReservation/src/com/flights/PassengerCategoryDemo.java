package com.flights;

import java.util.Scanner;

public class PassengerCategoryDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter passenger age: ");
        int age = sc.nextInt();

        if (age < 0 || age > 100) {
            System.out.println("Invalid age");
            return;
        }

        String category;

        if (age <= 1) {
            category = "Infant";
        } else if (age <= 11) {
            category = "Child";
        } else {
            category = "Adult";
        }

        System.out.println("Passenger Category: " + category);

        System.out.print("Has required travel document (true/false): ");
        boolean document = sc.nextBoolean();

        boolean eligible = true;

        if (!document) {
            eligible = false;
        }

        if (eligible) {
            System.out.println("Passenger is eligible for booking");
        } else {
            System.out.println("Passenger is not eligible: Missing travel document");
        }

        sc.close();
    }
}