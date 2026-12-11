package abstractdemo;

public class MainApp {
	public static void main(String[] args) {
		Customer c1 = new Customer(101, "askii", "hyd");
		Customer c2 = new Customer(102, "sai", "wgl");
		Customer c3 = new Customer(103, "Karthikey","canada");
		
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
	}
}

