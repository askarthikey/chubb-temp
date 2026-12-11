package bankingapp;

public class CustomerTransaction implements Runnable{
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
	public void run() {
		try {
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
		}
		catch(InsufficientFundsException e) {
			System.out.println(Thread.currentThread().getName()+" : "+e.getMessage());
		}
		
	}
}
