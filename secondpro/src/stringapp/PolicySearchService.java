package stringapp;

public class PolicySearchService {
	public void searchPolicy(InsurancePolicy[] policies, String searchText, String searchType) {
		String keyword = searchText.strip();
		switch(searchType.toLowerCase()) {
		case "customer"->{
			for(InsurancePolicy policy:policies) {
				if(policy!=null && policy.getCustomer().getCustomerName().toLowerCase().contains(keyword.toLowerCase())) {
					System.out.println(policy.generateSummary());
				}
			}
		}
		case "customer_first3"->{
			for(InsurancePolicy policy:policies) {
				if(policy!=null && policy.getCustomer().getCustomerName().toLowerCase().startsWith(keyword)) {
					System.out.println(policy.generateSummary());
				}
			}
		}
		case "status"->{
			for(InsurancePolicy policy:policies) {
				if(policy!=null && policy.getStatus().equalsIgnoreCase(keyword)) {
					System.out.println(policy.generateSummary());
				}
			}
		}
		case "activeOrPending"->{
			for(InsurancePolicy policy:policies) {
				if(policy!=null && (policy.getStatus().equalsIgnoreCase("active") || policy.getStatus().equalsIgnoreCase("pending"))) {
					System.out.println(policy.generateSummary());
				}
			}
		}
		case "city"->{
			for(InsurancePolicy policy:policies) {
				if(policy!=null && policy.getCustomer().getCity().equalsIgnoreCase(keyword)) {
					System.out.println(policy.generateSummary());
				}
			}
		}
		default -> System.out.println("Invalid");
		}
	}
}
