package exceptiondemo;

public class InsufficientCoverageException extends RuntimeException{
	public InsufficientCoverageException(String message) {
		super(message);
	}
}
