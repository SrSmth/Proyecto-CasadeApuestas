package co.edu.unbosque.model;

import java.io.Serializable;
import java.time.LocalDate;

public class ChanceDTO extends BetDTO implements Serializable {

	private static final long serialVersionUID = -4146487062700381639L;
	private String loteria;
	private int number1;
	private int number2;
	private int number3;
	private int number4;

	public ChanceDTO() {
		// TODO Auto-generated constructor stub
	}

	public ChanceDTO(String loteria, int number1, int number2, int number3, int number4) {
		super();
		this.loteria = loteria;
		this.number1 = number1;
		this.number2 = number2;
		this.number3 = number3;
		this.number4 = number4;
	}

	public ChanceDTO(String nameHeadquarters, long identificationNumber, LocalDate betDay, double betValue,
			boolean winBet, String loteria, int number1, int number2, int number3, int number4) {
		super(nameHeadquarters, identificationNumber, betDay, betValue, winBet);
		this.loteria = loteria;
		this.number1 = number1;
		this.number2 = number2;
		this.number3 = number3;
		this.number4 = number4;
	}

	public ChanceDTO(String nameHeadquarters, long identificationNumber, LocalDate betDay, double betValue,
			boolean winBet) {
		super(nameHeadquarters, identificationNumber, betDay, betValue, winBet);
		// TODO Auto-generated constructor stub
	}

	public String getLoteria() {
		return loteria;
	}

	public void setLoteria(String loteria) {
		this.loteria = loteria;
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

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public String toString() {
		return "ChanceDTO [loteria=" + loteria + ", number1=" + number1 + ", number2=" + number2 + ", number3="
				+ number3 + ", number4=" + number4 + "]" + "\n";
	}

	@Override
	public String toStringFull() {
		StringBuilder cadena = new StringBuilder();

		cadena.append("Loteria: " + loteria);
		cadena.append("El primer numero es: " + number1 + "\n");
		cadena.append("El segundo numero es: " + number2 + "\n");
		cadena.append("El tercer numero es: " + number3 + "\n");
		cadena.append("El cuarto numero es: " + number4 + "\n");

		return super.toStringFull() + cadena.toString();
	}

	public String toStringExceptWin() {
		StringBuilder cadena = new StringBuilder();

		cadena.append("Loteria: " + loteria);
		cadena.append("El primer numero es: " + number1 + "\n");
		cadena.append("El segundo numero es: " + number2 + "\n");
		cadena.append("El tercer numero es: " + number3 + "\n");
		cadena.append("El cuarto numero es: " + number4 + "\n");

		return super.toStringExceptWin() + cadena.toString();
	}

}
