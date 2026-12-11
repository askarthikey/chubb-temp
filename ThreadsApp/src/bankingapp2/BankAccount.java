package bankingapp2;

public class BankAccount implements TransactionService {
	private double balance;

	public BankAccount(double balance) {
		super();
		this.balance = balance;
	}

	@Override
	public synchronized void deposit(double amount) {
		// TODO Auto-generated method stub
		balance+=amount;
		System.out.println(Thread.currentThread().getName()+" Deposited "+amount);
		
	}

	@Override
	public synchronized void withdraw(double amount) throws InsufficientFundsException {
		if(amount<0) {
			throw new InsufficientFundsException("Invalid amount");
		}
		if(amount>balance) {
			throw new InsufficientFundsException("amount should be less");
		}
		// TODO Auto-generated method stub
		balance-=amount;
		System.out.println(Thread.currentThread().getName()+" Withdrawed " +amount);
		
	}

	@Override
	public synchronized void checkBalanace() {
		// TODO Auto-generated method stub
		System.out.println(Thread.currentThread().getName()+" Balance: "+balance);
	}
	
	
}
