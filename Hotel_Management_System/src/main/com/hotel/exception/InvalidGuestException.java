package main.com.hotel.exception;

@SuppressWarnings("serial")
public class InvalidGuestException extends RuntimeException {

	  public InvalidGuestException(String message) {
	        super(message);
	    }
	
}
