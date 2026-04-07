package co.edu.unbosque.model;

import java.io.Serializable;
import java.time.LocalDate;

public class SuperAstroDTO extends BetDTO implements Serializable {

	private static final long serialVersionUID = -2038936585115389718L;
	private int number1;
	private int number2;
	private int number3;
	private int number4;
	private String signZodiac;

	public SuperAstroDTO() {
		// TODO Auto-generated constructor stub
	}

	public SuperAstroDTO(int number1, int number2, int number3, int number4, String signZodiac) {
		super();
		this.number1 = number1;
		this.number2 = number2;
		this.number3 = number3;
		this.number4 = number4;
		this.signZodiac = signZodiac;
	}

	public SuperAstroDTO(String nameHeadquarters, long identificationNumber, LocalDate betDay, double betValue,
			boolean winBet, int number1, int number2, int number3, int number4, String signZodiac) {
		super(nameHeadquarters, identificationNumber, betDay, betValue, winBet);
		this.number1 = number1;
		this.number2 = number2;
		this.number3 = number3;
		this.number4 = number4;
		this.signZodiac = signZodiac;
	}

	public SuperAstroDTO(String nameHeadquarters, long identificationNumber, LocalDate betDay, double betValue,
			boolean winBet) {
		super(nameHeadquarters, identificationNumber, betDay, betValue, winBet);
		// TODO Auto-generated constructor stub
	}

	public int getNumber1() {
		return number1;
	}

	public void setNumber1(int number1) {
		this.number1 = number1;
	}

	public int getNumber2() {
		return number2;
	}

	public void setNumber2(int number2) {
		this.number2 = number2;
	}

	public int getNumber3() {
		return number3;
	}

	public void setNumber3(int number3) {
		this.number3 = number3;
	}

	public int getNumber4() {
		return number4;
	}

	public void setNumber4(int number4) {
		this.number4 = number4;
	}

	public String getSignZodiac() {
		return signZodiac;
	}

	public void setSignZodiac(String signZodiac) {
		this.signZodiac = signZodiac;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public String toStringFull() {
		StringBuilder cadena = new StringBuilder();

		cadena.append("El primer numero es: " + number1 + "\n");
		cadena.append("El segundo numero es: " + number2 + "\n");
		cadena.append("El tercer numero es: " + number3 + "\n");
		cadena.append("El cuarto numero es: " + number4 + "\n");
		cadena.append("Signo zodiacal" + signZodiac + "\n");
		return super.toStringFull() + cadena.toString();
	}

	public String toStringExceptWin() {
		StringBuilder cadena = new StringBuilder();

		cadena.append("El primer numero es: " + number1 + "\n");
		cadena.append("El segundo numero es: " + number2 + "\n");
		cadena.append("El tercer numero es: " + number3 + "\n");
		cadena.append("El cuarto numero es: " + number4 + "\n");
		cadena.append("Signo zodiacal" + signZodiac + "\n");

		return super.toStringExceptWin() + cadena.toString();
	}

}
