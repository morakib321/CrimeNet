
package CrimeNet;

public class NegativeValueException extends Exception{
	public NegativeValueException() {
		super("Negative value encountered");
	}
	
    public NegativeValueException(String message) {
        super(message);
    }

    public NegativeValueException(String message, Throwable cause) {
        super(message, cause);
    }

    public NegativeValueException(Throwable cause) {
        super(cause);
    }
	
	@Override
	public String toString() {
	    return "NegativeValueException: " + getMessage();
	}
	
	@Override
	public String getMessage() {
	    return "Custom Message: " + super.getMessage();
	}

}
