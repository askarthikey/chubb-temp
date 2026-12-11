package interfacedemo;

public abstract class InsurancePolicy {
	private String policyNumber;
	private double coverageAmount;
	private String status;
	private static int totalPolicies = 0;
	private Customer customer;
	
	public abstract double calculatePremium();

	public InsurancePolicy(String policyNumber, double coverageAmount, String status, Customer customer) {
		super();
		this.policyNumber = policyNumber.strip();
		this.coverageAmount = coverageAmount;
		this.status = status;
		this.customer = customer;
		totalPolicies++;
	}
	public String getPolicyNumber() {
		return policyNumber;
	}
	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}
	public double getCoverageAmount() {
		return coverageAmount;
	}
	public void setCoverageAmount(double coverageAmount) {
		this.coverageAmount = coverageAmount;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Customer getCustomer() {
		return customer;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	public static void setTotalPolicies(int totalPolicies) {
		InsurancePolicy.totalPolicies = totalPolicies;
	}
	public String generateSummary() {
		return "Policy: "+policyNumber+" | Customer: "+customer.getCustomerName()
		+" | Coverage: "+coverageAmount+" | Status: "+status;
	}
	public String extractNumeric(String s) {
		return s.substring(4,s.length());
	}
	public boolean validatePolicyNumber(String s) {
		if(s!=null && s.matches("INS-\\d{4})")){
			return true;
		}
		return false;
	}
	public static int getTotalPolicies() {
		return totalPolicies;
	}
}

