package com.flights;

public class FareCalculator {

    double getBaseFare(String cabinClass) {

        if (cabinClass.equalsIgnoreCase("Economy")) {
            return 5000;
        } else if (cabinClass.equalsIgnoreCase("Premium Economy")) {
            return 8000;
        } else if (cabinClass.equalsIgnoreCase("Business")) {
            return 15000;
        }

        return -1;
    }

    double calculateTotalFare(double baseFare,
                              int baggageCount,
                              boolean promoApplied) {

        if (baseFare < 0 || baggageCount < 0) {
            return -1;
        }

        double discount = 0;

        if (promoApplied) {
            discount = baseFare * 0.10;
        }

        double baggageCharge = baggageCount * 1000;

        return baseFare - discount + baggageCharge + 250;
    }

    // Method overloading: No-promotion calculation

    double calculateTotalFare(double baseFare, int baggageCount) {

        if (baseFare < 0 || baggageCount < 0) {
            return -1;
        }

        return baseFare + baggageCount * 1000 + 250;
    }
}
