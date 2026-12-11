package interfacedemo;

public class Customer {

	private int customerId;
	private String customerName;
	private String city;
	private int age;

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public Customer(int customerId, String customerName, String city, int age) {
		if(age<18) {
			throw new InvalidCustomerAgeException("Less than 18 yrs");
		}
		super();
		this.customerId = customerId;
		this.customerName = customerName;
		this.age = age;
		this.city = city;
	}

	public void displayCustomerDetails() {
		System.out.println("Customer ID " + customerId);
		System.out.println("Customer Name " + customerName);

		System.out.println("Customer City " + city);
	}

}