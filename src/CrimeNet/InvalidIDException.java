
package CrimeNet;

public class InvalidIDException extends Exception {

	public InvalidIDException() {
		super("Invalid ID encountered");
	}

	public InvalidIDException(String message) {
		super(message);
	}

	public InvalidIDException(String message, Throwable cause) {
		super(message, cause);
	}

	public InvalidIDException(Throwable cause) {
		super(cause);
	}

	@Override
	public String toString() {
		return "InvalidIDException: " + getMessage();
	}

	@Override
	public String getMessage() {
		return "Custom Error - " + super.getMessage();
	}
}
