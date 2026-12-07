package com.day1;

public class AppMain {

    public static void main(String[] args) {

        // Exercise 1: Company Configuration

        System.out.println("====== Company Details ======");

        Customer.displayCompanyDetails();


        // Exercise 2: Create Three Customers

        Customer c1 = new Customer(101, "Rahul", 35, "Pune");
        Customer c2 = new Customer(102, "Amit", 40, "Mumbai");
        Customer c3 = new Customer(103, "Priya", 28, "Hyderabad");


        // Create Five Policies

        InsurancePolicy p1 = new InsurancePolicy(5001, 1000000, 2, c1);
        InsurancePolicy p2 = new InsurancePolicy(5002, 500000, 1, c1);

        InsurancePolicy p3 = new InsurancePolicy(5003, 1500000, 3, c2);
        InsurancePolicy p4 = new InsurancePolicy(5004, 1000000, 2, c2);

        InsurancePolicy p5 = new InsurancePolicy(5005, 500000, 1, c3);


        // Display Policies

        System.out.println("\n====== Policy Details ======");

        p1.displayPolicyDetails();
        System.out.println();

        p2.displayPolicyDetails();
        System.out.println();

        p3.displayPolicyDetails();
        System.out.println();

        p4.displayPolicyDetails();
        System.out.println();

        p5.displayPolicyDetails();


        // Display Total Policy Count

        System.out.println("\n====== Policy Count ======");

        InsurancePolicy.displayPolicyCount();


        // Exercise 3: Shared Data Modification

        System.out.println("\n====== Shared Static Data ======");

        c1.companyName = "XYZ Insurance";

        System.out.println(c2.companyName);

        // Rewriting assignment using class name

        Customer.companyName = "XYZ Insurance";

        System.out.println(Customer.companyName);
    }
}