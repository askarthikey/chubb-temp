package com.day1;

public class ExerMain {
	public static void main(String[] args) {
		Customer c1 = new Customer(101, "Rahul", 25, "Hyderabad");
		Customer new1=c1,new2=c1,new3=c1;
		c1.setCustomerName("Apoorva");
		System.out.println(new1.getCustomerName());
		Customer c2 = new Customer(102, "Priya", 28, "Bangalore");
		InsuranceRecord r1 = new InsuranceRecord(1001, "Rahul");
		InsuranceRecord r2 = new InsuranceRecord(1002, "Priya");
		InsuranceRecord r3 = new InsuranceRecord(1003, "Apoorva");
		InsuranceRecord r4 = new InsuranceRecord(1004, "Karthik");
		InsuranceRecord r5 = new InsuranceRecord(1005, "Mahesh");
		r1=r2=r3=null;
		System.gc();
		System.out.println("Main done");
	}
}
