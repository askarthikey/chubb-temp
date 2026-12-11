package com.main;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.dao.BankDAO;
import com.dao.BankingDAOImpl;
import com.exception.BankException;
import com.model.AccountType;
import com.model.BankAccount;

public class BankingApp {
	public static void main(String[] args) {
		BankDAO bankingDAO = new BankingDAOImpl();
//		try {
//			bankingDAO.createAccount(new BankAccount(101,"askii",1000,AccountType.SAVING_ACCOUNT));
//			bankingDAO.createAccount(new BankAccount(102,"apoorva",2000,AccountType.SALARY_ACCOUNT));
			
			System.out.println("Loading Account: ");
			bankingDAO.loadAllAccounts().forEach(System.out::println);
			bankingDAO.loadAllAccounts().sort((a,b)->a.customerName().compareTo(b.customerName()));
			bankingDAO.loadAllAccounts().forEach(System.out::println);
			List<BankAccount> accts = bankingDAO.loadAllAccounts();
//			accts.stream().map(acc->acc.customerName()).forEach(System.out::println);
//			long count = accts.stream().filter(acc->acc.balance()>500).count();
//			System.out.println(count);
//			System.out.println("print first top ");
//			BankAccount acc = bankingDAO.loadAllAccounts()
//			        .stream()
//			        .filter(a -> a.balance() > 2500)
//			        .findFirst()
//			        .orElse(null);
//
//			System.out.println("Total Customers : " + acc);


//			System.out.println("print matches anyMatch ");
//			boolean acc = bankingDAO.loadAllAccounts()
//			        .stream()
//			        .anyMatch(a -> a.balance() > 3000);
//
//			System.out.println("Total Customers : " + acc);
			
			
//			System.out.println("print matches allMatch ");
//			boolean acc = bankingDAO.loadAllAccounts()
//			        .stream()
//			        .allMatch(a -> a.balance() >0);
//
//			System.out.println("Total Customers : " + acc);
			
//			System.out.println("print matches noneMatch ");
//			boolean acc = bankingDAO.loadAllAccounts()
//			        .stream()
//			        .noneMatch(a -> a.balance() <0);
//
//			System.out.println("Total Customers : " + acc);
			
//			BankAccount mn = accts.stream().min((a,b)->Double.compare(a.balance(), b.balance())).orElseThrow();
//			BankAccount mx = accts.stream().max((a,b)->Double.compare(a.balance(), b.balance())).orElseThrow();
//			System.out.println(mx+" "+mn);
//			System.out.println(bankingDAO.searchAccount(102));
			
//			List<BankAccount> acc = bankingDAO.getAccountByType(AccountType.SALARY_ACCOUNT);
//			acc.forEach(System.out::println);
			
//			bankingDAO.updateAccount(101, 50000);
//			
//			bankingDAO.updateAccountType(101, AccountType.FIXED_DEPOSIT);
//			bankingDAO.updateBalanceAndName(101, 100000, "Apoorva Sai");
//			
//			List<BankAccount> accs = bankingDAO.getHighBalanceAccounts(15000);
//			accs.forEach(System.out::println);
			
			Map<AccountType, List<BankAccount>> groupedAcc = bankingDAO.loadAllAccounts().stream()
					.collect(Collectors.groupingBy(account -> account.accountType()));
			System.out.println(groupedAcc);
			
			groupedAcc.forEach((type, list)->{
				System.out.println("\n"+type);
				list.forEach(System.out::println);
			});
			
			System.out.println("Collect customer names into list");
			List<String>customerNames = bankingDAO.loadAllAccounts().stream()
					.filter(a->a.balance()>2000).map(a->a.customerName()).toList();
			System.out.println(customerNames);
			
//			System.out.println("Total balance of all customers");
//			double Totalbalance = bankingDAO.loadAllAccounts().stream().map(a->a.balance())
//					.reduce(0.0, (total,curbalance)->total+curbalance);
//			System.out.println("Total bal: "+Totalbalance);
//			
//			bankingDAO.loadAllAccounts().stream().map(a->a.accountType()).distinct().forEach(System.out::println);
//		}
//		catch(BankException e) {
//			System.out.println("Exception:"+e.getMessage());
//		}
	}
}
