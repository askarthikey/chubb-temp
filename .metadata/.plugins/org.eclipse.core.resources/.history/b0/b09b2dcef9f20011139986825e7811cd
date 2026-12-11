package banking;

public class BankAccount implements BankingService {
	private String accountHolder;
	private double balance;
	private TransactionValidator validator;
	
	public BankAccount(String accountHolder, double balance, TransactionValidator validator) {
		super();
		this.accountHolder = accountHolder;
		this.balance = balance;
		this.validator = validator;
	}

	@Override
	public void deposit(double amount) throws InvalidAmountException {
		if(!validator.validate(amount)) {
			throw new InvalidAmountException("Invalid deposit");
		}
		balance+=amount;
		System.out.println("Deposit success: "+amount);
		
	}

	@Override
	public void withdraw(double amount) throws InsufficientFundsException,InvalidAmountException {
		if(!validator.validate(amount)) {
			throw new InvalidAmountException("Invalid amount");
		}
		if(amount>balance) {
			throw new InsufficientFundsException("Insufficient funds");
		}
		balance-=amount;
		System.out.println("withdraw success");
	}	

	@Override
	public double checkBalance() {
		return balance;
	}
	
}
