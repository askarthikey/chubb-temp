package bankingapp;

public class Main {
	public static void main(String[] args) throws InterruptedException {
		BankAccount account = new BankAccount(10000);
		// creating the threads
		Thread cus1 = new Thread(new CustomerTransaction(account, TransactionType.DEPOSIT, 5000),"Apoorva");
		Thread cus2 = new Thread(new CustomerTransaction(account, TransactionType.WITHDRAW, 12000),"Sai");
		cus1.start();
		cus1.join();
		cus2.start();
		cus2.join();
		account.checkBalanace();
		
	}
}
