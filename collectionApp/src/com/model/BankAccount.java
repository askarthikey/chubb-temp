package com.model;

public record BankAccount(
		int accountNumber,
		String customerName,
		double balance,
		AccountType accountType
		) {}
