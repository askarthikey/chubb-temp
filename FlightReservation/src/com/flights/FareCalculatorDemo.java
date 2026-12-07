package com.flights;

public class FareCalculatorDemo {
    public static void main(String[] args) {

        FareCalculator fc = new FareCalculator();

        double baseFare = fc.getBaseFare("Premium Economy");

        double total = fc.calculateTotalFare(baseFare, 0, false);

        System.out.println("Total Fare: Rs." + total);

        double total2 = fc.calculateTotalFare(baseFare, 0);

        System.out.println("Total without promotion: Rs." + total2);
    }
}
