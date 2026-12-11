package com.dao;

import java.util.List;

import com.exception.BankException;
import com.model.AccountType;
import com.model.BankAccount;

public interface BankDAO {
	public void createAccount(BankAccount account) throws BankException;
	public List<BankAccount> loadAllAccounts();
	public BankAccount searchAccount(int accNo) throws BankException;
	public void deleteAccount(int accNo) throws BankException;
	public List<BankAccount> getAccountByType(AccountType type);
	public void updateAccount(int accNo, double newBalance) throws BankException;
	public List<BankAccount> getHighBalanceAccounts(double amount);
	public void updateName(int accNo, String name) throws BankException;
	public void updateAccountType(int accNo, AccountType type) throws BankException;
	public void updateBalanceAndName(int accNo,double balance, String name) throws BankException;
	
}
