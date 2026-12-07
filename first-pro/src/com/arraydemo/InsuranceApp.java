package com.arraydemo;

import java.util.Scanner;

public class InsuranceApp {

	public static void main(String[] args) {
		 Scanner scanner= new Scanner(System.in);
		 
		 String branchName="Pune";
		 if(args.length > 0) {
			 branchName=args[0];
		 }
		 System.out.println("Branch Name is "+ branchName );
		 System.out.println("\n Enter number of customers....!");
		 int customerCount= scanner.nextInt();
		 if(customerCount <1 || customerCount >5) {
			 System.out.println("Invalid count");
			 scanner.close();
			 return;
		 }
		 Customer[] customers= new Customer[customerCount];
		 for(int i=0; i<customerCount; i++) {
			 System.out.println("\nRegister Customer "+(i+1));
			 System.out.println("Customer ID");
			 int id= scanner.nextInt();
			 scanner.nextLine();
			 System.out.println("Customer Name");
			 String name= scanner.nextLine();
		 
			 System.out.println("Customer Age");
			 int age= scanner.nextInt();
			 scanner.nextLine();
			 System.out.println("Customer City");
			 String city= scanner.nextLine();
			 
			 customers[i]=new Customer(id, name, age, city);
		 }
     scanner.close();
	}

}
