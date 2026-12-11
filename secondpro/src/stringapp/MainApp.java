package stringapp;

public class MainApp {
	public static void main(String[] args) {
		Customer c1 = new Customer(101, "askii", "hyd");
		Customer c2 = new Customer(102, "sai", "wgl");
		Customer c3 = new Customer(103, "Karthikey","canada");
		
		InsurancePolicy[] policies = new InsurancePolicy[5];
		policies[0] = new InsurancePolicy("POL101", 500000, "Active", c1);
		policies[1] = new InsurancePolicy("POL102", 750000, "Active", c2);
		policies[2] = new InsurancePolicy("POL103", 300000, "Expired", c3);
		policies[3] = new InsurancePolicy("POL104", 900000, "Active", c1);
		policies[4] = new InsurancePolicy("POL105", 450000, "Pending", c2);
		
		PolicySearchService searchService = new PolicySearchService();
		System.out.println("Search by customer: ");
		searchService.searchPolicy(policies, "askii","customer");
		System.out.println("Search by status: ");
		searchService.searchPolicy(policies, "active", "status");
		System.out.println("Search by city");
		searchService.searchPolicy(policies, "hyd", "city");
		
		Customer[] customers = new Customer[3];
		customers[0]= new Customer(101, "askii", "hyd");
		customers[1] = new Customer(102, "sai", "wgl");
		customers[2] = new Customer(103, "Karthikey","canada");
		for(Customer c:customers) {
			searchService.searchPolicy(policies,c.getCustomerName(), "customer");
		}
	}
}
