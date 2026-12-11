package insurance_app;

public class InsurancePolicy {

    private String policyNumber, customerName, policyType, city;
    private double premiumAmount, claimAmount;
    private PolicyStatus status;

    public InsurancePolicy(String policyNumber, String customerName, String policyType,
            double premiumAmount, double claimAmount, PolicyStatus status, String city) {
        this.policyNumber = policyNumber;
        this.customerName = customerName;
        this.policyType = policyType;
        this.premiumAmount = premiumAmount;
        this.claimAmount = claimAmount;
        this.status = status;
        this.city = city;
    }

	public String getPolicyNumber() { return policyNumber; }
    public String getCustomerName() { return customerName; }
    public String getPolicyType() { return policyType; }
    public double getPremiumAmount() { return premiumAmount; }
    public double getClaimAmount() { return claimAmount; }
    public PolicyStatus getStatus() { return status; }
    public String getCity() { return city; }

    @Override
    public String toString() {
        return """
                Policy Number : %s
                Customer      : %s
                Policy Type   : %s
                Premium       : %.2f
                Claim         : %.2f
                Status        : %s
                City          : %s
                """.formatted(policyNumber, customerName, policyType, premiumAmount, claimAmount, status, city);
    }
}