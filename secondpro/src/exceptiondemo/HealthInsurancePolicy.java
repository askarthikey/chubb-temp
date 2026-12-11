package exceptiondemo;

import exceptiondemo.InvalidPaymentException;

public class HealthInsurancePolicy extends InsurancePolicy{
	public HealthInsurancePolicy(String policyNumber, double coverageAmount, String status, Customer customer) {
		super(policyNumber,coverageAmount, status, customer);
	}

	public double calculatePremium() {
		double premium = getCoverageAmount()*0.035;
		if(getCustomer().getAge()>45) {
			premium+=premium*0.20;
		}
		return premium;
	}
	public void processClaim(double claimAmount) {
		if(claimAmount>getCoverageAmount()) {
			throw new InsufficientCoverageException("claim exceeded");
		}
		else System.out.println("Health claim approved: $"+claimAmount);
	}
	public double calculateRenewedPremium() {
		return calculatePremium()*0.95;
	}

	public void makePayment(double amount) {
		if(amount<=0) {
			throw new InvalidPaymentException("wrong payment");
		}
		else if(amount>1.1*calculatePremium()) {
			throw new InvalidPaymentException("Wrong payment");	
		}
		System.out.println("Health payment received "+amount);
		
	}
}
