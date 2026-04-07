package co.edu.unbosque.util;

public class NegativeNumberException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6240708018115255348L;

	public NegativeNumberException() {
		super("Los números negativos no son validos, intente de nuevo");
	}

	public NegativeNumberException(String message) {
		super(message);
	}

}
