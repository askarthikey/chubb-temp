package banking;
// SAM => single abstract method => interface or abstract class having only one method

@FunctionalInterface
public interface TransactionValidator {
	boolean validate(double amount);
}
