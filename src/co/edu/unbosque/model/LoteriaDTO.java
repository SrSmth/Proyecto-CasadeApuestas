package co.edu.unbosque.model;

import java.io.Serializable;
import java.time.LocalDate;

public class LoteriaDTO extends BetDTO implements Serializable {

	private static final long serialVersionUID = -3827249967171913204L;

	private String loteria;
	private int ticketNumber;
	private int serieNumber;

	public LoteriaDTO() {
		// TODO Auto-generated constructor stub
	}

	public LoteriaDTO(String nameHeadquarters, long identificationNumber, LocalDate betDay, double betValue,
			boolean winBet, String loteria, int ticketNumber, int serieNumber) {
		super(nameHeadquarters, identificationNumber, betDay, betValue, winBet);
		this.loteria = loteria;
		this.ticketNumber = ticketNumber;
		this.serieNumber = serieNumber;
	}

	public String getLoteria() {
		return loteria;
	}

	public void setLoteria(String loteria) {
		this.loteria = loteria;
	}

	public int getTicketNumber() {
		return ticketNumber;
	}

	public void setTicketNumber(int ticketNumber) {
		this.ticketNumber = ticketNumber;
	}

	public int getSerieNumber() {
		return serieNumber;
	}

	public void setSerieNumber(int serieNumber) {
		this.serieNumber = serieNumber;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public String toString() {
		return "LoteriaDTO [loteria=" + loteria + ", ticketNumber=" + ticketNumber + ", serieNumber=" + serieNumber
				+ "]" + "\n";
	}

	@Override
	public String toStringFull() {
		StringBuilder cadena = new StringBuilder();
		cadena.append("Loteria: " + loteria + "\n");
		cadena.append("Tiquete: " + ticketNumber + "\n");
		cadena.append("El tercer numero es: " + serieNumber + "\n");

		return super.toStringFull() + cadena.toString();
	}

	public String toStringExceptWin() {
		StringBuilder cadena = new StringBuilder();
		cadena.append("Loteria: " + loteria + "\n");
		cadena.append("Tiquete: " + ticketNumber + "\n");
		cadena.append("El tercer numero es: " + serieNumber + "\n");

		return super.toStringExceptWin() + cadena.toString();
	}

}
