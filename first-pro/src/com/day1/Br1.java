package com.day1;

import java.util.Scanner;

public class Br1 {
	public static void main(String[] args) {
		Scanner scanner= new Scanner(System.in);
		
		System.out.println("===== Insurance Registration======");
		System.out.print("Enter Customer Name ");
		String customerName= scanner.nextLine();
		System.out.print("Enter Customer Age ");
		int age;
		while(!scanner.hasNextInt()) {
			String bad = scanner.next();
			System.out.println(bad+" is not an integer, please enter crct one");
		}
		age = scanner.nextInt();
		System.out.print("Enter Customer email:");
		String email = scanner.next();
		System.out.print("Enter Customer phone number: ");
		String phoneNumber = scanner.next();
		System.out.print("Enter Customer City: ");
		String city = scanner.next();
		System.out.print("Enter Coverage Amount (500000 /1000000/ 1500000) : ");
		int coverageAmount= scanner.nextInt();
		System.out.print("Enter Policy term (1 /2/ 3 Years) : ");
		int policyTerm= scanner.nextInt();
		System.out.print("Enter policy type (Individual/Family/Senior Citizen): ");
		String policyType = scanner.next();
		
		double basePremium=0;
		double ageLoading=0;
		double discount=0;
		double totalPremium=0;
		boolean eligible=true;
		
		if(age < 18) {
			System.out.println("Customer is not eligible");
			eligible=false;
		}
		else if(age >60){
			System.out.println("Manual underwriting required");
			eligible=false;
		}
		if(eligible) {
			if(coverageAmount == 500000) {
				basePremium=8000;
			}
			else if(coverageAmount == 1000000) {
				basePremium=12000;
			}
			else if(coverageAmount == 1500000) {
				basePremium=16000;
			}
			else {
				System.out.println("Invalid coverage amount ");
				eligible=false;
			}
		}
		if(eligible) {
			if(age >=46) {
				ageLoading= basePremium*0.20;
			}
			else if(age >=63) {
				ageLoading= basePremium*0.10;
			}
		}
		if(eligible) {
			if(policyTerm==2) {
				discount=(basePremium+ageLoading)*0.05;
			}
			else if(policyTerm==3) {
				discount=(basePremium+ageLoading)*0.10;
			}
			else if(policyTerm==1){
				discount=0;
			}
			else{
				System.out.println("Invalid Policy Term");
				eligible=false;
			}
		}
		
		if(eligible) {
			if(policyType.equals("Individual")) {
				discount+=(basePremium+ageLoading)*0.01;
			}
			else if(policyType.equals("Family")) {
				discount+=(basePremium+ageLoading)*0.02;
			}
			else if(policyType.equals("Senior Citizen")) {
				discount+=(basePremium+ageLoading)*0.03;
			}
			else {
				System.out.println("Invalid");
				eligible = false;
			}
		}
		
		// step final calculate premium
		if(eligible) {
			totalPremium= basePremium+ageLoading-discount;
			//display final data
			System.out.println("\n======Insurance Quotation=====");
			System.out.println("Customer Type : "+ customerName);
			System.out.println("Customer Age : "+ age);
			System.out.println("Customer email "+email);
			System.out.println("Customer phone number: "+phoneNumber);
			System.out.println("Customer city: "+city);
			System.out.println("Coverage : Rs. "+ coverageAmount);
			System.out.println("Policy Term : "+ policyTerm + " years");
			
			System.out.println("====================");
			System.out.println("Base Premium : Rs. "+ basePremium);
			System.out.println("Age Loading : Rs. "+ ageLoading);
			System.out.println("Discount : Rs. "+ discount);
			
			System.out.println("==================");
			System.out.println("FInal Premium : Rs. "+ totalPremium);
			System.out.println("===================");
		}
		else {
			System.out.println("Invalid details found, please enter valid details");
		}
		scanner.close();
	}

}
