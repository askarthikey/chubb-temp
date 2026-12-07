package com.day1;

public class StringPool {
	public static void main(String[] args) {
		String s1 = "Chubb Insurance", s2 = "Chubb Insurance";
		String s3 = new String("Chubb Insurance");
		System.out.println(s1==s2);
		System.out.println(s1==s3);
		System.out.println(s1.equals(s3));
	}
}
