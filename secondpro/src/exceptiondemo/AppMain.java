package exceptiondemo;

import java.util.*;

public class AppMain {
	
	public static void generateDocument(boolean available)
            throws PolicyDocumentException {

        if (!available) {
            throw new PolicyDocumentException(
                "Policy document generation failed!"
            );
        }

        System.out.println("Document generated successfully");
    }
	
	public static void validatePolicy(String policyNumber)
            throws InvalidPolicyException {

        if (!policyNumber.matches("POL[0-9]{5}")) {
            throw new InvalidPolicyException("Invalid Policy Number!");
        }

        System.out.println("Valid Policy Number");
    }
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			int a = sc.nextInt();
		}
		catch(InputMismatchException e) {
			System.out.println(e.getMessage());
		}
		try {
            validatePolicy("POL12345");
            validatePolicy("ABC123");
        }
        catch (InvalidPolicyException e) {
            System.out.println(e.getMessage());
        }
		try {
            generateDocument(false);
        }
        catch (PolicyDocumentException e) {
            System.out.println(e.getMessage());
        }
		finally {
			System.out.println("Done with main");
		}
		
	}
}
