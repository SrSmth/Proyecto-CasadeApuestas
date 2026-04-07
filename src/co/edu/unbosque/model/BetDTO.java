
package co.edu.unbosque.model;

import java.io.Serializable;
import java.time.LocalDate;

public class BetDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -8071666381143434557L;

	private String nameHeadquarters;
	private long identificationNumber;
	private LocalDate betDay;
	private double betValue;
	private boolean winBet;

	public BetDTO() {
		// TODO Auto-generated constructor stub
	}

	public BetDTO(String nameHeadquarters, long identificationNumber, LocalDate betDay, double betValue,
			boolean winBet) {
		super();
		this.nameHeadquarters = nameHeadquarters;
		this.identificationNumber = identificationNumber;
		this.betDay = betDay;
		this.betValue = betValue;
		this.winBet = winBet;
	}

	public String getNameHeadquarters() {
		return nameHeadquarters;
	}

	public void setNameHeadquarters(String nameHeadquarters) {
		this.nameHeadquarters = nameHeadquarters;
	}

	public long getIdentificationNumber() {
		return identificationNumber;
	}

	public void setIdentificationNumber(long identificationNumber) {
		this.identificationNumber = identificationNumber;
	}

	public LocalDate getBetDay() {
		return betDay;
	}

	public void setBetDay(LocalDate betDay) {
		this.betDay = betDay;
	}

	public double getBetValue() {
		return betValue;
	}

	public void setBetValue(double betValue) {
		this.betValue = betValue;
	}

	public boolean isWinBet() {
		return winBet;
	}

	public void setWinBet(boolean winBet) {
		this.winBet = winBet;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String toStringFull() {
	StringBuilder cadena = new StringBuilder();
	cadena.append("Nombre de sede: "+nameHeadquarters);
	cadena.append("Numero de identificacion: "+identificationNumber);
	cadena.append("Día de la apuesta: "+betDay);
	cadena.append("Valor de la apuesta: "+betValue);
	cadena.append("Apuesta ganada? "+winBet);
	return cadena.toString();
	}
	
	public String toStringExceptWin() {
		StringBuilder cadena = new StringBuilder();
		cadena.append("Nombre de sede: "+nameHeadquarters);
		cadena.append("Numero de identificacion: "+identificationNumber);
		cadena.append("Día de la apuesta: "+betDay);
		cadena.append("Valor de la apuesta: "+betValue);

		return cadena.toString();
		}

}
