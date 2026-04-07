package co.edu.unbosque.controller;

import co.edu.unbosque.model.BalotoDTO;

import co.edu.unbosque.model.persistence.BalotoDAO;
import co.edu.unbosque.model.persistence.BetDAO;
import co.edu.unbosque.model.persistence.BettingHouseDAO;
import co.edu.unbosque.model.persistence.GamblerDAO;
import co.edu.unbosque.model.persistence.HeadquarterDAO;
import co.edu.unbosque.util.CharactersLettersNotValidException;
import co.edu.unbosque.util.NegativeNumberException;
import co.edu.unbosque.view.Console;

public class Controller {

	private BettingHouseDAO bDAO;
	private Console con;
	private GamblerDAO gamblerDAO;
	private BalotoDAO balotoDAO;
	private BetDAO betDAO;
	private HeadquarterDAO headDAO;

	public Controller() {
		headDAO = new HeadquarterDAO();
		betDAO = new BetDAO();
		gamblerDAO = new GamblerDAO();
		balotoDAO = new BalotoDAO();
		bDAO = new BettingHouseDAO();
		con = new Console();
	}

	public void run() {

		mainLoop: while (true) {

			con.printWithNewLine("1.Configuracion \n 2.Registro \n 3.Jugar \n 4.Salir");
			int key = con.readInt();
			con.burnLine();
			switch (key) {
			case 1:

				con.printWithNewLine("1. Configuración casa \n 2. Configuración sedes de la casa");
				int op = con.readInt();
				switch (op) {
				case 1:
					configurationBettingHouse();

					break;
				case 2:

					configurationHeadquarter();
					break;

				default:
					con.printWithNewLine("Opcion invalida");
					break;
				}

				break;
			case 2:

				CheckIn();

				break;
			case 3:
				loginAndPLay();
				break;
			case 4:
				con.printWithNewLine("Ha salido del programa");

				break mainLoop;

			default:
				con.printWithNewLine("Opción invalida");
				break;
			}
		}

	}

	public void configurationBettingHouse() {
		con.printWithNewLine(
				"Casa de apuestas: \n 1.Agregar \n 2.Eliminar \n 3.Actualizar \n 4. mostrar \n 5.Consultas \n 6.Consulta por cliente y sede \n 7.Numero de apuestas por sede");
		int op = con.readInt();
		con.burnLine();
		switch (op) {
		case 1:

			con.printWithNewLine("Ingrese el nombre de la casa de apuestas");
			String name = con.readLine();
			con.printWithNewLine("Ingrese el numero de sedes de la casa de apuestas");
			String numberHeadquarters = con.readLine();
			con.printWithNewLine("Ingrese el presupuesto total de la casa de apuestas");
			String totalBudget = con.readLine();

			bDAO.create(name, numberHeadquarters, totalBudget);

			break;

		case 2:

			con.printWithNewLine("Ingrese la casa a eliminar");
			int index = con.readInt();
			if (bDAO.delete(index)) {
				con.printWithNewLine("Casa eliminada");
			} else {
				con.printWithNewLine("Casa no eliminada");
			}

			break;
		case 3:

			con.printWithNewLine("Ingrese la casa a actualizar");
			int update = con.readInt();
			con.printWithNewLine("Ingrese el nuevo nombre de la casa de apuestas");
			String newName = con.readLine();
			con.printWithNewLine("Ingrese el nuevo numero de sedes de la casa de apuestas");
			String newNumberHeadquarters = con.readLine();
			con.printWithNewLine("Ingrese el nuevo presupuesto total de la casa de apuestas");
			String newTotalBudget = con.readLine();

			if (bDAO.update(update, newName, newNumberHeadquarters, newTotalBudget)) {
				con.printWithNewLine("Casa actualizada");
			} else {
				con.printWithNewLine("Casa no actualizada");
			}
			break;
		case 4:

			con.printWithNewLine(bDAO.readAll());

			break;

		case 5:

			con.printWithNewLine("Ingrese el nombre de la sede para filtrar los clientes por sede");
			String headquarter = con.readLine();
			con.printWithNewLine(gamblerDAO.readByHeadquarter(headquarter));
			con.printWithNewLine("Ingrese el index del usuario para conocer su valor de apuestas totales");
			int indexValue = con.readInt();
			con.printWithNewLine("Apuestas totales del cliente: " + betDAO.totalValueGambler(indexValue));
			break;

		case 6:

			con.printWithNewLine("Ingrese el index del usuario a buscar");
			int indexClient = con.readInt();
			con.burnLine();
			con.printWithNewLine("Ingrese la sede del usuario ");
			String headquarterDetails = con.readLine();
			con.printWithNewLine("Apuestas por usuario y sede:  "
					+ balotoDAO.betForClientAndHeadquarter(indexClient, headquarterDetails));
			break;

		case 7:

			con.printWithNewLine("Ingrese el nombre de la sede para conocer todas las apuestas de esa sede");
			String headquarterForTotalBet = con.readLine();
			con.printWithNewLine(betDAO.totalBetHeadquarter(headquarterForTotalBet));
			break;

		default:
			con.printWithNewLine("Opción invalida");
			break;
		}
	}

	public void configurationHeadquarter() {
		con.printWithNewLine("Sedes: \n 1.Agregar \n 2.Eliminar \n 3.Actualizar \n 4. mostrar  ");
		int key = con.readInt();
		con.readLine();
		switch (key) {
		case 1:

			con.printWithNewLine(
					"Tiene que configurar todas las sedes que puso anteriormente, cuando las cree podra continuar ");

			for (int i = 0; i < bDAO.numberHeadquarter(); i++) {
				con.printWithNewLine("Ingrese el nombre de la sede " + (i + 1));
				String nameHeadquarter = con.readLine();
				con.printWithNewLine("Ingrese la localidad de la sede");
				String location = con.readLine();
				con.printWithNewLine("Ingrese el número de empleados de la sede");
				String budget = con.readLine();
				headDAO.create(nameHeadquarter, location, budget);
			}

			break;
		case 2:

			con.printWithNewLine("Ingrese la casa a eliminar");
			int index = con.readInt();
			if (bDAO.delete(index)) {
				con.printWithNewLine("Casa eliminada");
			} else {
				con.printWithNewLine("Casa no eliminada");
			}

			break;
		case 3:
			con.printWithNewLine("Ingrese la casa a actualizar");
			int update = con.readInt();
			con.printWithNewLine("Ingrese el nombre de la sede ");
			String newNameHeadquarter = con.readLine();
			con.printWithNewLine("Ingrese la localidad de la sede");
			String newLocation = con.readLine();
			con.printWithNewLine("Ingrese el número de empleados de la sede");
			String newBudget = con.readLine();
			if (headDAO.update(update, newNameHeadquarter, newLocation, newBudget)) {
				con.printWithNewLine("sede actualizada");
			} else {
				con.printWithNewLine("sede no actualizada");
			}

			break;
		case 4:
			con.printWithNewLine(headDAO.readAll());

			break;

		default:
			con.printWithNewLine("Opción invalida");
			break;
		}
	}

	public void CheckIn() {

		con.printWithNewLine("Registro apostadores \n 1.Agregar \n 2.Eliminar \n 3.Actualizar \n 4.Mostrar");
		int key = con.readInt();
		con.readLine();
		switch (key) {
		case 1:
			con.printWithNewLine("Ingrese su nombre completo");
			String fullName = con.readLine();
			con.printWithNewLine("Ingrese su numero de identificacion");
			String identificationNumber = con.readLine();
			con.printWithNewLine("Ingrese el nombre de la sede donde juega");
			String headquarter = con.readLine();
			con.printWithNewLine("Ingrese su dirección de residencia");
			String address = con.readLine();
			con.printWithNewLine("Ingrese su celular");
			String phoneNumber = con.readLine();
			con.printWithNewLine("Ingrese el usuario que usara para logear");
			String user = con.readLine();
			con.printWithNewLine("Ingrese la contraseña que usara para logear");
			String password = con.readLine();

			gamblerDAO.create(fullName, identificationNumber, headquarter, address, phoneNumber, user, password);

			break;
		case 2:
			con.printWithNewLine("Ingrese el apostador a eliminar");
			int index = con.readInt();
			if (gamblerDAO.delete(index)) {
				con.printWithNewLine("Apostador eliminado");
			} else {
				con.printWithNewLine("Apostador no eliminado");
			}

			break;
		case 3:
			con.printWithNewLine("Ingrese el apostador a actualizar");
			int update = con.readInt();
			con.printWithNewLine("Ingrese su nombre completo");
			String newFullName = con.readLine();
			con.printWithNewLine("Ingrese su numero de identificacion");
			String newIdentificationNumber = con.readLine();
			con.printWithNewLine("Ingrese el nombre de la sede donde juega");
			String newHeadquarter = con.readLine();
			con.printWithNewLine("Ingrese su dirección de residencia");
			String newAddress = con.readLine();
			con.printWithNewLine("Ingrese su celular");
			String newPhoneNumber = con.readLine();
			con.printWithNewLine("Ingrese el usuario que usara para logear");
			String newUser = con.readLine();
			con.printWithNewLine("Ingrese la contraseña que usara para logear");
			String newPassword = con.readLine();
			if (gamblerDAO.update(update, newFullName, newIdentificationNumber, newHeadquarter, newAddress,
					newPhoneNumber, newUser, newPassword))

				break;
		case 4:
			con.printWithNewLine(gamblerDAO.readAll());
			break;

		default:
			con.printWithNewLine("Opción invalida");
			break;
		}
	}

	public void loginAndPLay() {

		con.printWithNewLine("Ingrese su usuario");
		String user = con.readLine();
		con.printWithNewLine("Ingrese su contraseña");
		String password = con.readLine();
		int indexGambler = gamblerDAO.login(user, password);
		con.printWithNewLine("index usuario: " + indexGambler);
		if (indexGambler >= 0) {

			con.printWithNewLine(
					"En que desea apostar \n  1.Lotería \n 2.Superastro \n 3.Baloto \n 4.BetPlay \n 5.Chance ");
			int key = con.readInt();
			con.burnLine();
			switch (key) {
			case 1:

				break;
			case 2:

				break;
			case 3:

				con.printWithNewLine("Apuestas Baloto \n  1.Crear  \n 2.Eliminar \n 3.Actualizar \n 4.Mostrar");

				int op = con.readInt();
				con.burnLine();
				switch (op) {
				case 1:

					con.printWithNewLine("valor de la apuesta");
					String betValue = con.readLine();
					con.printWithNewLine("Ingrese el número 1");
					String number1 = con.readLine();
					con.printWithNewLine("Ingrese el número 2");
					String number2 = con.readLine();
					con.printWithNewLine("Ingrese el número 3");
					String number3 = con.readLine();
					con.printWithNewLine("Ingrese el número 4");
					String number4 = con.readLine();
					con.printWithNewLine("Ingrese el número 5");
					String number5 = con.readLine();
					con.printWithNewLine("Ingrese el número 6");
					String number6 = con.readLine();

					balotoDAO.create(indexGambler, betValue, number1, number2, number3, number4, number5, number6);

					BalotoDTO balotoTemp = new BalotoDTO();

					balotoTemp = balotoDAO.createForPolymorphism(indexGambler, betValue, number1, number2, number3,
							number4, number5, number6);

					betDAO.createObject(balotoTemp);
					con.printWithNewLine(betDAO.readAll());

//					InvernalTreeDTO nuevo = new InvernalTreeDTO(nameTemp, scientificNameTemp, floralTemp, logWidthTemp,
//							minTemperatureTemp);
//
//					tdao.create(nuevo);

					break;
				case 2:

					con.printWithNewLine("Ingrese la apuestas a eliminar");
					int indexDelete = con.readInt();
					if (balotoDAO.delete(indexDelete)) {
						con.printWithNewLine("Apuesta eliminada");
					} else {
						con.printWithNewLine("Aposta no eliminado");
					}

					break;
				case 3:

					con.printWithNewLine("Ingrese la apuestas a actualizar");
					int indexUpdate = con.readInt();
					con.printWithNewLine("valor de la apuesta");
					String newBetValue = con.readLine();
					con.printWithNewLine("Ingrese el número 1");
					String newNumber1 = con.readLine();
					con.printWithNewLine("Ingrese el número 2");
					String newNumber2 = con.readLine();
					con.printWithNewLine("Ingrese el número 3");
					String newNumber3 = con.readLine();
					con.printWithNewLine("Ingrese el número 4");
					String newNumber4 = con.readLine();
					con.printWithNewLine("Ingrese el número 5");
					String newNumber5 = con.readLine();
					con.printWithNewLine("Ingrese el número 6");
					String newNumber6 = con.readLine();
					if (balotoDAO.updateForGambler(indexGambler, indexUpdate, newBetValue, newNumber1, newNumber2,
							newNumber3, newNumber4, newNumber5, newNumber6)) {
						con.printWithNewLine("Apuesta actualizada");
					} else {
						con.printWithNewLine("Error al actualizar la apuestas");
					}

					break;
				case 4:

					con.printWithNewLine(balotoDAO.readByGambler(indexGambler));
					break;

				default:
					con.printWithNewLine("Opcion invalida");
					break;
				}

				break;
			case 4:

				break;
			case 5:

				break;

			default:
				con.printWithNewLine("Opcion invalida");
				break;
			}

		} else {
			con.printWithNewLine("Revise credenciales");

		}
	}

	public void checkNumberLong(Long number) throws NegativeNumberException {
		if (number < 0) {
			throw new NegativeNumberException();
		} else {

		}

	}

	public void checkNumberInt(int number) throws NegativeNumberException {
		if (number < 0) {
			throw new NegativeNumberException("El número no pueden ser negativo");
		} else {

		}
	}

	public void checkNumberString(String number) throws NegativeNumberException {

		if (Integer.parseInt(number) < 0) {
			throw new NegativeNumberException();
		} else {

		}

	}

	public void checkCharactersletters(String letters) throws CharactersLettersNotValidException {
		for (char c : letters.toCharArray()) {

			if (Character.isWhitespace(c)) {
				continue;
			}

			if (!Character.isAlphabetic(c)) {
				throw new CharactersLettersNotValidException();
			} else {

			}
		}

	}

}
