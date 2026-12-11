package com.policy.main;

import java.util.Scanner;

import com.policy.exception.DuplicatePolicyException;
import com.policy.exception.PolicyNotFoundException;
import com.policy.model.HealthInsurance;
import com.policy.model.InsurancePolicy;
import com.policy.model.LifeInsurance;
import com.policy.model.PolicyDetails;
import com.policy.model.PolicyStatus;
import com.policy.service.InsuranceService;
import com.policy.service.InsuranceServiceImpl;
import com.policy.util.InputValidator;

public class Main {

    private final InsuranceService insuranceService;
    private final InputValidator inputValidator;

    public Main(InsuranceService insuranceService,
                InputValidator inputValidator) {

        this.insuranceService = insuranceService;
        this.inputValidator = inputValidator;
    }

    public static void main(String[] args) {

        var scanner = new Scanner(System.in);

        var service = new InsuranceServiceImpl();
        var validator = new InputValidator(scanner);

        var application = new Main(service, validator);

        application.start();

        scanner.close();
    }

    public void start() {

        int choice;

        do {
            displayMenu();

            choice = inputValidator.readInt("Enter your choice: ");

            switch (choice) {

                case 1 -> addHealthInsurance();

                case 2 -> addLifeInsurance();

                case 3 -> searchPolicy();

                case 4 -> displayPolicies(
                        insuranceService.getAllPolicies()
                );

                case 5 -> displayPolicies(
                        insuranceService.getHealthPolicies()
                );

                case 6 -> displayPolicies(
                        insuranceService.getLifePolicies()
                );

                case 7 -> System.out.println(
                        "Thank you for using Insurance Policy Management!"
                );

                default -> System.out.println("Invalid choice!");
            }

        } while (choice != 7);
    }

    private void displayMenu() {

        System.out.println("""

                ========================================
                       INSURANCE POLICY MANAGEMENT
                ========================================
                1. Add Health Insurance
                2. Add Life Insurance
                3. Search Policy by Number
                4. Display All Policies
                5. Display Health Insurance Policies
                6. Display Life Insurance Policies
                7. Exit
                ========================================
                """);
    }

    private void addHealthInsurance() {

        addPolicy(true);
    }

    private void addLifeInsurance() {

        addPolicy(false);
    }

    private void addPolicy(boolean isHealthInsurance) {

        int policyNumber = inputValidator.readInt("Policy Number: ");

        String customerName =
                inputValidator.readString("Customer Name: ");

        String insuranceCompany =
                inputValidator.readString("Insurance Company: ");

        String policyType =
                inputValidator.readString("Policy Type: ");

        double premiumAmount =
                inputValidator.readDouble("Premium Amount: ");

        PolicyStatus policyStatus = readPolicyStatus();

        var details = new PolicyDetails(
                policyNumber,
                customerName,
                insuranceCompany,
                policyType,
                premiumAmount,
                policyStatus
        );

        InsurancePolicy policy = isHealthInsurance
                ? new HealthInsurance(details)
                : new LifeInsurance(details);

        try {

            insuranceService.addPolicy(policy);

            System.out.println("\nInsurance policy added successfully!");

        } catch (DuplicatePolicyException e) {

            System.out.println("\nError: " + e.getMessage());
        }
    }

    private PolicyStatus readPolicyStatus() {

        while (true) {

            System.out.println("\nAvailable Policy Status:");

            for (var status : PolicyStatus.values()) {
                System.out.println(status);
            }

            String input = inputValidator.readString("Policy Status: ");

            try {
                return PolicyStatus.valueOf(
                        input.toUpperCase()
                );
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid policy status!");
            }
        }
    }

    private void searchPolicy() {

        int policyNumber =
                inputValidator.readInt("Enter Policy Number: ");

        try {

            var policy = insuranceService.findPolicyByNumber(policyNumber);

            System.out.println("\nPolicy Found!");

            displayPolicy(policy.get());

        } catch (PolicyNotFoundException e) {

            System.out.println("\nError: " + e.getMessage());
        }
    }

    private void displayPolicies(
            java.util.List<InsurancePolicy> policies) {

        if (policies.isEmpty()) {
            System.out.println("\nNo policies found!");
            return;
        }

        System.out.println("\n========== POLICY DETAILS ==========");

        policies.forEach(this::displayPolicy);
    }

    private void displayPolicy(InsurancePolicy policy) {

        var details = policy.details();

        System.out.println("""

                ------------------------------------
                Policy Number      : %d
                Customer           : %s
                Insurance Company  : %s
                Policy Type        : %s
                Premium            : %.2f
                Status             : %s
                Category           : %s
                ------------------------------------
                """.formatted(
                    details.policyNumber(),
                    details.customerName(),
                    details.insuranceCompany(),
                    details.policyType(),
                    details.premiumAmount(),
                    details.policyStatus(),
                    policy.getClass().getSimpleName()
                ));
    }
}
