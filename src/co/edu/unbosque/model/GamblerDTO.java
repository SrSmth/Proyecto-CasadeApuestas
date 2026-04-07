package co.edu.unbosque.model;

import java.io.Serializable;

public class GamblerDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6787525731114441532L;
	private String fullName;
	private long identificationNumber;
	private String headquarter;
	private String address;
	private Long phoneNumber;
	private String user;
	private String password;

	public GamblerDTO() {
		// TODO Auto-generated constructor stub
	}

	public GamblerDTO(String fullName, long identificationNumber, String headquarter, String address, Long phoneNumber,
			String user, String password) {
		super();
		this.fullName = fullName;
		this.identificationNumber = identificationNumber;
		this.headquarter = headquarter;
		this.address = address;
		this.phoneNumber = phoneNumber;
		this.user = user;
		this.password = password;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public long getIdentificationNumber() {
		return identificationNumber;
	}

	public void setIdentificationNumber(long identificationNumber) {
		this.identificationNumber = identificationNumber;
	}

	public String getHeadquarter() {
		return headquarter;
	}

	public void setHeadquarter(String headquarter) {
		this.headquarter = headquarter;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Long getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(Long phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public String toString() {
		StringBuilder cadena = new StringBuilder();
		cadena.append("El nombre completo es: " + fullName + "\n");
		cadena.append("El numero de cedula es: " + identificationNumber + "\n");
		cadena.append("El nombre de la sede es: " + headquarter + "\n");
		cadena.append("La direccion es: " + address + "\n");
		cadena.append("El numero telefonico: " + phoneNumber + "\n");
		cadena.append("Usuario: " + user + "\n");
		cadena.append("Contraseña: " + password + "\n");
		return cadena.toString();
	}

}
