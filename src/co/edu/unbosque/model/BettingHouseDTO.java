package co.edu.unbosque.model;

import java.io.Serializable;

public class BettingHouseDTO implements Serializable {

	private static final long serialVersionUID = -7598323637221214078L;
	private String name;
	private int numberHeadquarter;
	private double totalBudget;

	public BettingHouseDTO() {
		// TODO Auto-generated constructor stub
	}

	public BettingHouseDTO(String name, int numberHeadquarters, double totalBudget) {
		super();
		this.name = name;
		this.numberHeadquarter = numberHeadquarters;
		this.totalBudget = totalBudget;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getNumberHeadquarters() {
		return numberHeadquarter;
	}

	public void setNumberHeadquarters(int numberHeadquarters) {
		this.numberHeadquarter = numberHeadquarters;
	}

	public double getTotalBudget() {
		return totalBudget;
	}

	public void setTotalBudget(double totalBudget) {
		this.totalBudget = totalBudget;
	}

	@Override
	public String toString() {
		return "CasaDeApuesta [name=" + name + ", numberHeadquarters=" + numberHeadquarter + ", totalBudget="
				+ totalBudget + "]"+"\n";
	}

	
	
}