package interfacedemo;

public interface Renewable {
	public double calculateRenewedPremium();
	
	public default void renewMessage() {
		System.out.println("Policy is eligible");
	}
}
