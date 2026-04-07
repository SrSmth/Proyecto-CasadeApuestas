package co.edu.unbosque.util;

public class CharactersLettersNotValidException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2229778909808967352L;
	
	
	public CharactersLettersNotValidException() {
		super("Caracteres no validos");
	}
	

	public CharactersLettersNotValidException(String message) {
		super(message);
	}


}
