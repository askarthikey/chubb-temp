package banking;

public class AppMain {
	public static void main(String[] args) {
		TransactionValidator validator = amount -> amount>0;
		BankingService account = new BankAccount("askii", 500000, validator);
		try {
			account.deposit(100000);
			account.withdraw(50000);
			System.out.println("available balance is "+ account.checkBalance());
			account.withdraw(1000000);
		}
		catch(InsufficientFundsException | InvalidAmountException e) {
			System.out.println("Exception: 	"+ e.getMessage());
		}
	}
}
