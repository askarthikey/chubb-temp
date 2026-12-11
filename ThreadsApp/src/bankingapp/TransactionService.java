package bankingapp;

public interface TransactionService {
	public void deposit(double amount);
	public void withdraw(double amount) throws InsufficientFundsException;
	public void checkBalanace();
	

}
