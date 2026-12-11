package bankingapp2;

import java.util.concurrent.Callable;

public class CustomerTransaction implements Callable<String>{
	private BankAccount account;
	private TransactionType transactionType;
	private double amount;
	public CustomerTransaction(BankAccount account, TransactionType transactionType, double amount) {
		super();
		this.account = account;
		this.transactionType = transactionType;
		this.amount = amount;
	}
	
	@Override
	public String call() throws InterruptedException {
		try {
			Thread.sleep(5000);
			switch(transactionType) {
			case DEPOSIT:
				account.deposit(amount);
				break;
			case WITHDRAW:
				account.withdraw(amount);
				break;
			case CHECK_BALANCE:
				account.checkBalanace();
				break;
			}
			return Thread.currentThread().getName()+" Transaction Successful ";
		}
		catch(InsufficientFundsException e) {
			return Thread.currentThread().getName()+" Transaction failed ";
		}
		
	}
}
