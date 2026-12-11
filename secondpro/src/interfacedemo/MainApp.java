package interfacedemo;

public class MainApp {
	public static void main(String[] args) {
		Customer c1 = new Customer(101, "askii", "hyd",21);
		Customer c2 = new Customer(102, "sai", "wgl",19);
		Customer c3 = new Customer(103, "Karthikey","canada",25);
		
		InsurancePolicy[] policies = new InsurancePolicy[5];
		policies[0] = new HealthInsurancePolicy("INS-1001", 500000, "Active", c1);
		policies[1] = new LifeInsurancePolicy ("INS-1002", 750000, "Active", c2,2);
		policies[2] = new HealthInsurancePolicy  ("INS-1003", 300000, "Expired", c3);
		policies[3] = new LifeInsurancePolicy ("INS-1004", 900000, "Active", c1,3);
		policies[4] = new HealthInsurancePolicy("INS-1005", 450000, "Pending", c2);
		for(InsurancePolicy policy:policies) {
			System.out.println(policy.generateSummary());
			System.out.println("==========================");
		}
		System.out.println("Total policies: "+ InsurancePolicy.getTotalPolicies());
		System.out.println("============================");
		for(InsurancePolicy policy:policies) {
			System.out.println(policy.getPolicyNumber() +" "+policy.calculatePremium());
			if(policy instanceof Payable) {
				Payable payable = (Payable) policy;
				payable.makePayment(policy.calculatePremium());
			}
			if(policy instanceof Payable) {
				Renewable renew= (Renewable) policy;
				renew.renewMessage();
				System.out.println("renewal premium: "+renew.calculateRenewedPremium());
			}
			if(policy instanceof Claimable) {
				 Claimable claim= (Claimable)policy;
				 claim.processClaim(1000000);
				 
			 }
			
		}
	}
}

