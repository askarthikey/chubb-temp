package com.day1;

public class InsurancePolicy {

    private int policyNumber;
    private int coverageAmount;
    private int policyTerm;
    private Customer customer;
    
 // Static policy counter
    static int policyCount = 0;

    public InsurancePolicy(int policyNumber, int coverageAmount,
                           int policyTerm, Customer customer) {

        this.policyNumber = policyNumber;
        this.coverageAmount = coverageAmount;
        this.policyTerm = policyTerm;
        this.customer = customer;

        policyCount++;
    }
    
    public static void displayPolicyCount() {

        System.out.println("Total Policies: " + policyCount);
    }

    public double calculatePremium() {

        if (coverageAmount <= 0 || policyTerm <= 0) {
            return -1;
        }

        return (coverageAmount * 0.05) / policyTerm;
    }

    public void displayPolicyDetails() {

        System.out.println("Policy Number: " + policyNumber);
        System.out.println("Coverage Amount: ₹" + coverageAmount);
        System.out.println("Policy Term: " + policyTerm + " years");
        System.out.println("Premium: ₹" + calculatePremium());
        System.out.println("Customer: " + customer.getCustomerName());
    }
}