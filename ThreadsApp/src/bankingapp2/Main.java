package bankingapp2;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {
	public static void main(String[] args) throws InterruptedException, ExecutionException {
		BankAccount account = new BankAccount(10000);
		
		ExecutorService service = Executors.newFixedThreadPool(2);
		
		Future<String> f1 = service.submit(new CustomerTransaction(account, TransactionType.DEPOSIT, 5000));
		Future<String> f2 = service.submit(new CustomerTransaction(account, TransactionType.WITHDRAW, 12000));
		Future<String> f3 = service.submit(new CustomerTransaction(account, TransactionType.DEPOSIT, 12000));
		System.out.println(f1.get());
		System.out.println(f2.get());
		System.out.println(f3.get());
		service.shutdown();
		account.checkBalanace();
		
	}
}
