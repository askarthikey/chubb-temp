package com.flights;

import java.util.Scanner;

public class FareInputDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter passenger name: ");
        String name = sc.nextLine();

        System.out.print("Enter cabin choice (1-Economy, 2-Premium, 3-Business): ");
        int choice = sc.nextInt();

        System.out.print("Enter baggage count: ");
        int baggage = sc.nextInt();

        System.out.print("Promotion available (true/false): ");
        boolean promo = sc.nextBoolean();

        int baseFare = 0;

        if (choice == 1) {
            baseFare = 5000;
        } else if (choice == 2) {
            baseFare = 8000;
        } else if (choice == 3) {
            baseFare = 15000;
        } else {
            System.out.println("Invalid cabin choice");
            return;
        }

        if (baggage < 0) {
            System.out.println("Invalid baggage count");
            return;
        }

        double discountAmount = 0;

        if (promo) {
            discountAmount = baseFare * 0.10;
        }

        int baggageCharge = baggage * 1000;
        int bookingFee = 250;

        double total = baseFare - discountAmount
                     + baggageCharge + bookingFee;

        System.out.println("\n----- FARE BREAKDOWN -----");
        System.out.println("Passenger: " + name);
        System.out.println("Base Fare: Rs." + baseFare);
        System.out.println("Discount: Rs." + discountAmount);
        System.out.println("Baggage: Rs." + baggageCharge);
        System.out.println("Booking Fee: Rs." + bookingFee);
        System.out.println("Final Fare: Rs." + total);

        sc.close();
    }
}