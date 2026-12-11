package interfacedemo;

public class LifeInsurancePolicy extends InsurancePolicy{
	private int policyTerm;
	
	public LifeInsurancePolicy(String policyNumber, double coverageAmount, String status, Customer customer,
			int policyTerm) {
		super(policyNumber, coverageAmount, status, customer);
		this.policyTerm = policyTerm;
	}

	@Override
	public double calculatePremium() {
		double premium = getCoverageAmount()*0.008*policyTerm;
		if(policyTerm>=3) {
			premium-=premium*0.03;
		}
		return premium;
	}
}
