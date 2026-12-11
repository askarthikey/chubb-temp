package com.dao;

import java.util.ArrayList;
import java.util.List;

import com.exception.BankException;
import com.model.AccountType;
import com.model.BankAccount;

public class BankingDAOImpl implements BankDAO {
	
	private static List<BankAccount> accounts = new ArrayList<>();
	
	static {
		accounts.addAll(List.of(
				new BankAccount(101,"Apoorva",2000,AccountType.CURRENT_ACCOUNT),
				new BankAccount(105,"Sai",1000,AccountType.FIXED_DEPOSIT),
				new BankAccount(103,"Karthikey",3000,AccountType.SALARY_ACCOUNT)
				));
		System.out.println("Accounts loaded");
	}

	@Override
	public void createAccount(BankAccount account) throws BankException {
		// TODO Auto-generated method stub
		if(account.balance()<0) {
			throw new BankException("Invalid opening balance");
		}
		for(BankAccount existing: accounts) {
			if(existing.accountNumber() == account.accountNumber()) {
				throw new BankException("Account already exists");
			}
		}
		accounts.add(account);
		System.out.println("Account created");
	}

	@Override
	public List<BankAccount> loadAllAccounts() {
		// TODO Auto-generated method stub
		return accounts;
	}

	@Override
	public BankAccount searchAccount(int accNo) throws BankException {
		// TODO Auto-generated method stub
		for(BankAccount account:accounts) {
			if(account.accountNumber() == accNo) {
				return account;
			}
		}
		throw new BankException("Account not found");
	}

	@Override
	public void deleteAccount(int accNo) throws BankException {
		// TODO Auto-generated method stub
		BankAccount acc;
//		try{
			acc = searchAccount(accNo);
			accounts.remove(acc);
			System.out.println("Deletion succesful");
//		}
//		catch(BankException e) {
//			System.out.println("Exception: "+e.getMessage());
//		}
	}

	@Override
	public List<BankAccount> getAccountByType(AccountType type) {
		// TODO Auto-generated method stub
		return accounts.stream().filter(account->account.accountType()==type).toList();
	}

	@Override
	public void updateAccount(int accNo, double newBalance) throws BankException {
		// TODO Auto-generated method stub
		if(newBalance<0) {
			throw new BankException("Invalid new balance");
		}
		BankAccount acc = searchAccount(accNo);
		int index = accounts.indexOf(acc);
		BankAccount updated = new BankAccount(
				acc.accountNumber(),
				acc.customerName(),
				newBalance,
				acc.accountType()
				);
		accounts.set(index, updated);
		
	}

	@Override
	public List<BankAccount> getHighBalanceAccounts(double amount) {
		// TODO Auto-generated method stub
		return accounts.stream().filter(acc->acc.balance()>=amount).toList();
//		List<BankAccount> highBalance = new ArrayList<BankAccount>();
//		for(BankAccount acc: accounts) {
//			if(acc.balance()>=amount) {
//				highBalance.add(acc);
//			}
//		}
//		return highBalance;
	}

	@Override
	public void updateName(int accNo, String name) throws BankException {
		// TODO Auto-generated method stub
		BankAccount acc = searchAccount(accNo), newAcc = new BankAccount(
				acc.accountNumber(),
				name,
				acc.balance(),
				acc.accountType()
				);
		int index = accounts.indexOf(acc);
		accounts.set(index, newAcc);
	}

	@Override
	public void updateAccountType(int accNo, AccountType type) throws BankException {
		// TODO Auto-generated method stub
		BankAccount acc = searchAccount(accNo), newAcc = new BankAccount(
				acc.accountNumber(),
				acc.customerName(),
				acc.balance(),
				type
				);
		int index = accounts.indexOf(acc);
		accounts.set(index, newAcc);
	}

	@Override
	public void updateBalanceAndName(int accNo, double balance, String name) throws BankException {
		// TODO Auto-generated method stub
		BankAccount acc = searchAccount(accNo),newAcc = new BankAccount(
				acc.accountNumber(),
				name,
				balance,
				acc.accountType()
				);
		int index = accounts.indexOf(acc);
		accounts.set(index, newAcc);
		// or this can also be done by calling updateBalance and updateName in this
	}

}
