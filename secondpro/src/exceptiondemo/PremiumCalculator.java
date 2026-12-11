package exceptiondemo;

public class PremiumCalculator {
	public static void main(String[] args) {
		int coverageAmount = 500000;
		int policyTerm = 0;
		try{
			int premiumAmount = coverageAmount/policyTerm;
			System.out.println(premiumAmount);
		}
		catch(Exception e) {
			System.out.println("Policy term cant be zero");
		}
		
		System.out.println("completed");
	}
}
