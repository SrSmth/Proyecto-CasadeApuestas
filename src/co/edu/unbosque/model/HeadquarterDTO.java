package co.edu.unbosque.model;

import java.io.Serializable;

public class HeadquarterDTO implements Serializable {

	
	/**
	 * 
	 */
	private static final long serialVersionUID = -3522931663583156955L;
	private String nameHeadquarters;
	private String location;
	private int employeeNumber;
	private double budget;
	
	
	public HeadquarterDTO() {
		// TODO Auto-generated constructor stub
	}


	public HeadquarterDTO(String nameHeadquarters, String location, int employeeNumber, double budget) {
		super();
		this.nameHeadquarters = nameHeadquarters;
		this.location = location;
		this.employeeNumber = employeeNumber;
		this.budget = budget;
	}


	public String getNameHeadquarters() {
		return nameHeadquarters;
	}


	public void setNameHeadquarters(String nameHeadquarters) {
		this.nameHeadquarters = nameHeadquarters;
	}


	public String getLocation() {
		return location;
	}


	public void setLocation(String location) {
		this.location = location;
	}


	public int getEmployeeNumber() {
		return employeeNumber;
	}


	public void setEmployeeNumber(int employeeNumber) {
		this.employeeNumber = employeeNumber;
	}


	public double getBudget() {
		return budget;
	}


	public void setBudget(double budget) {
		this.budget = budget;
	}


	public static long getSerialversionuid() {
		return serialVersionUID;
	}


	@Override
	public String toString() {
		return "Sedes: [nameHeadquarters=" + nameHeadquarters + ", location=" + location + ", employeeNumber="
				+ employeeNumber + ", budget=" + budget + "]"+"\n";
	}


	


	
	
}
