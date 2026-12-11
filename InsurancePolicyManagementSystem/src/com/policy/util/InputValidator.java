
package com.policy.util;

import java.util.Scanner;

public class InputValidator {

    private final Scanner scanner;

    public InputValidator(Scanner scanner) {
        this.scanner = scanner;
    }

    public int readInt(String message) {

        while (true) {
            System.out.print(message);

            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid integer!");
            }
        }
    }

    public double readDouble(String message) {

        while (true) {
            System.out.print(message);

            String input = scanner.nextLine();

            try {
                double value = Double.parseDouble(input.trim());

                if (Double.isFinite(value) && value > 0) {
                    return value;
                }

                System.out.println("Enter a positive amount!");
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid amount!");
            }
        }
    }

    public String readString(String message) {

        while (true) {
            System.out.print(message);

            String input = scanner.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Input cannot be empty!");
        }
    }
}
