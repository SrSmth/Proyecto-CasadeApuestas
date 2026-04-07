package co.edu.unbosque.model.persistence;

import java.time.LocalDate;
import java.util.ArrayList;

import co.edu.unbosque.model.GamblerDTO;
import co.edu.unbosque.model.HeadquarterDTO;

import co.edu.unbosque.model.SuperAstroDTO;

public class SuperAstroDAO implements CRUDOperationToBet {

	private ArrayList<SuperAstroDTO> listSuperAstro;
	private ArrayList<GamblerDTO> copyListGambler;
	private ArrayList<HeadquarterDTO> copyHeadquarters;
	public final String SERIAL_FILENAME = "apuestas-superastro.dat";

	public SuperAstroDAO() {
		copyHeadquarters = new ArrayList<>();
		copyListGambler = new ArrayList<>();
		listSuperAstro = new ArrayList<>();

		if (FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME) != null) {
			Object temp = FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME);
			@SuppressWarnings("unchecked")
			ArrayList<SuperAstroDTO> temp2 = (ArrayList<SuperAstroDTO>) temp;
			listSuperAstro = temp2;
		} else {
			listSuperAstro = new ArrayList<>();
		}
		if (FileHandler.serializableOpenAndReadFile("apostadores.dat") != null) {
			Object temp3 = FileHandler.serializableOpenAndReadFile("apostadores.dat");
			@SuppressWarnings("unchecked")
			ArrayList<GamblerDTO> temp4 = (ArrayList<GamblerDTO>) temp3;
			copyListGambler = temp4;
		} else {
			copyListGambler = new ArrayList<>();
		}

		if (FileHandler.serializableOpenAndReadFile("sedes.dat") != null) {
			Object temp5 = FileHandler.serializableOpenAndReadFile("sedes.dat");
			@SuppressWarnings("unchecked")
			ArrayList<HeadquarterDTO> temp6 = (ArrayList<HeadquarterDTO>) temp5;
			copyHeadquarters = temp6;
		} else {
			copyHeadquarters = new ArrayList<>();
		}
		// TODO Auto-generated constructor stub
	}

	public void writeSerializable() {
		FileHandler.serializableOpenAndWriteFile(SERIAL_FILENAME, listSuperAstro);
	}

	@Override
	public void create(int index, String... args) {

		updateCopy();

		SuperAstroDTO newSuperAstro = new SuperAstroDTO();

		newSuperAstro.setIdentificationNumber(copyListGambler.get(index).getIdentificationNumber());
		String tempHead = copyListGambler.get(index).getHeadquarter();

		for (int i = 0; i < copyHeadquarters.size(); i++) {
			if (copyHeadquarters.get(i).getNameHeadquarters().equals(tempHead)) {
				newSuperAstro.setNameHeadquarters(copyHeadquarters.get(i).getNameHeadquarters());
				break;
			}
		}
		LocalDate today = LocalDate.now();
		newSuperAstro.setBetDay(today);
		newSuperAstro.setWinBet(false);
		newSuperAstro.setBetValue(Double.parseDouble(args[0]));
		newSuperAstro.setNumber1(Integer.parseInt(args[1]));
		newSuperAstro.setNumber2(Integer.parseInt(args[2]));
		newSuperAstro.setNumber3(Integer.parseInt(args[3]));
		newSuperAstro.setNumber4(Integer.parseInt(args[4]));
		newSuperAstro.setSignZodiac(args[5]);

		listSuperAstro.add(newSuperAstro);
		writeSerializable();

	}

	public SuperAstroDTO createForPolymorphism(int index, String... args) {

		updateCopy();

		SuperAstroDTO newSuperAstro = new SuperAstroDTO();

		newSuperAstro.setIdentificationNumber(copyListGambler.get(index).getIdentificationNumber());
		String tempHead = copyListGambler.get(index).getHeadquarter();

		for (int i = 0; i < copyHeadquarters.size(); i++) {
			if (copyHeadquarters.get(i).getNameHeadquarters().equals(tempHead)) {
				newSuperAstro.setNameHeadquarters(copyHeadquarters.get(i).getNameHeadquarters());
				break;
			}
		}
		LocalDate today = LocalDate.now();
		newSuperAstro.setBetDay(today);
		newSuperAstro.setWinBet(false);
		newSuperAstro.setBetValue(Double.parseDouble(args[0]));
		newSuperAstro.setNumber1(Integer.parseInt(args[1]));
		newSuperAstro.setNumber2(Integer.parseInt(args[2]));
		newSuperAstro.setNumber3(Integer.parseInt(args[3]));
		newSuperAstro.setNumber4(Integer.parseInt(args[4]));
		newSuperAstro.setSignZodiac(args[5]);

		return newSuperAstro;

	}

	@Override
	public boolean update(int index, String... newData) {

		updateCopy();

		if (index < 0 || index >= listSuperAstro.size()) {
			return false;
		} else {

			LocalDate today = LocalDate.now();
			listSuperAstro.get(index).setBetDay(today);

			if (!newData[0].isBlank() || !newData[0].isEmpty() || !newData[0].equals("")) {
				try {
					listSuperAstro.get(index).setBetValue(Double.parseDouble(newData[1]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}
			}
			if (!newData[1].isBlank() || !newData[1].isEmpty() || !newData[1].equals("")) {
				try {
					listSuperAstro.get(index).setNumber1(Integer.parseInt(newData[1]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[2].isBlank() || !newData[2].isEmpty() || !newData[2].equals("")) {
				try {
					listSuperAstro.get(index).setNumber2(Integer.parseInt(newData[2]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[3].isBlank() || !newData[3].isEmpty() || !newData[3].equals("")) {
				try {
					listSuperAstro.get(index).setNumber3(Integer.parseInt(newData[3]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[4].isBlank() || !newData[4].isEmpty() || !newData[4].equals("")) {
				try {
					listSuperAstro.get(index).setNumber4(Integer.parseInt(newData[4]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[5].isBlank() || !newData[5].isEmpty()) {
				try {
					listSuperAstro.get(index).setSignZodiac(newData[5]);
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			writeSerializable();
			return true;
		}
	}

	@Override
	public boolean delete(int index) {

		updateCopy();

		if (index < 0 || index >= listSuperAstro.size()) {
			return false;
		} else {
			listSuperAstro.remove(index);
			writeSerializable();
			return true;
		}
	}

	@Override
	public String readAll() {
		updateCopy();
		int index = 0;
		String content = "";
		for (SuperAstroDTO s : listSuperAstro) {
			content += index + ". " + s.toString();
			index++;

		}
		return content;
	}

	@Override
	public boolean updateForGambler(int indexGambler, int index, String... newData) {
		updateCopy();

		if (index < 0 || index >= listSuperAstro.size()) {
			return false;
		} else if (copyListGambler.get(indexGambler).getIdentificationNumber() != listSuperAstro.get(index)
				.getIdentificationNumber()) {
			return false;
		} else {

			LocalDate today = LocalDate.now();
			listSuperAstro.get(index).setBetDay(today);

			if (!newData[0].isBlank() || !newData[0].isEmpty() || !newData[0].equals("")) {
				try {
					listSuperAstro.get(index).setBetValue(Double.parseDouble(newData[1]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}
			}
			if (!newData[1].isBlank() || !newData[1].isEmpty() || !newData[1].equals("")) {
				try {
					listSuperAstro.get(index).setNumber1(Integer.parseInt(newData[1]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[2].isBlank() || !newData[2].isEmpty() || !newData[2].equals("")) {
				try {
					listSuperAstro.get(index).setNumber2(Integer.parseInt(newData[2]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[3].isBlank() || !newData[3].isEmpty() || !newData[3].equals("")) {
				try {
					listSuperAstro.get(index).setNumber3(Integer.parseInt(newData[3]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[4].isBlank() || !newData[4].isEmpty() || !newData[4].equals("")) {
				try {
					listSuperAstro.get(index).setNumber4(Integer.parseInt(newData[4]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[5].isBlank() || !newData[5].isEmpty()) {
				try {
					listSuperAstro.get(index).setSignZodiac(newData[5]);
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			writeSerializable();
			return true;
		}
	}

	@Override
	public boolean deleteForGambler(int indexGambler, int index) {
		updateCopy();

		if (index < 0 || index >= listSuperAstro.size()) {
			return false;
		} else if (copyListGambler.get(indexGambler).getIdentificationNumber() != listSuperAstro.get(index)
				.getIdentificationNumber()) {
			return false;
		} else {
			listSuperAstro.remove(index);
			writeSerializable();
			return true;
		}
	}

	@Override
	public String readByGambler(int index) {
		updateCopy();

		String content = "";
		for (int i = 0; i < listSuperAstro.size(); i++) {
			SuperAstroDTO s = listSuperAstro.get(i);
			if (copyListGambler.get(index).getIdentificationNumber() == s.getIdentificationNumber()) {
				content += i + ". " + s.toStringExceptWin();

			}
		}
		return content;
	}

	@Override
	public String readByGamblerFull(int indexGambler) {
		updateCopy();

		String content = "";
		for (int i = 0; i < listSuperAstro.size(); i++) {
			SuperAstroDTO s = listSuperAstro.get(i);
			if (copyListGambler.get(indexGambler).getIdentificationNumber() == s.getIdentificationNumber()) {
				content += i + ". " + s.toStringFull();

			}
		}
		return content;
	}

	@Override
	public String readByGamblerExceptWin(int indexGambler) {
		String content = "";
		for (int i = 0; i < listSuperAstro.size(); i++) {
			SuperAstroDTO s = listSuperAstro.get(i);
			if (copyListGambler.get(indexGambler).getIdentificationNumber() == s.getIdentificationNumber()) {
				content += i + ". " + s.toStringExceptWin();

			}
		}
		return content;
	}

	@Override
	public String betForClientAndHeadquarter(int index, String... args) {
		updateCopy();
		String content = "";

		for (int i = 0; i < listSuperAstro.size(); i++) {
			SuperAstroDTO s = listSuperAstro.get(i);

			if (copyListGambler.get(index).getIdentificationNumber() == listSuperAstro.get(i).getIdentificationNumber()
					&& args[0].equals(listSuperAstro.get(i).getNameHeadquarters())) {
				content += s.toString();
			}
		}
		return content;
	}

	@Override
	public int betTypeGame() {
		updateCopy();

		int totalTypeGame = listSuperAstro.size() + 1;

		return totalTypeGame;
	}

	@Override
	public void updateCopy() {
		if (FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME) != null) {
			Object temp = FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME);
			@SuppressWarnings("unchecked")
			ArrayList<SuperAstroDTO> temp2 = (ArrayList<SuperAstroDTO>) temp;
			listSuperAstro = temp2;
		} else {
			listSuperAstro = new ArrayList<>();
		}
		if (FileHandler.serializableOpenAndReadFile("apostadores.dat") != null) {
			Object temp3 = FileHandler.serializableOpenAndReadFile("apostadores.dat");
			@SuppressWarnings("unchecked")
			ArrayList<GamblerDTO> temp4 = (ArrayList<GamblerDTO>) temp3;
			copyListGambler = temp4;
		} else {
			copyListGambler = new ArrayList<>();
		}

		if (FileHandler.serializableOpenAndReadFile("sedes.dat") != null) {
			Object temp5 = FileHandler.serializableOpenAndReadFile("sedes.dat");
			@SuppressWarnings("unchecked")
			ArrayList<HeadquarterDTO> temp6 = (ArrayList<HeadquarterDTO>) temp5;
			copyHeadquarters = temp6;
		} else {
			copyHeadquarters = new ArrayList<>();
		}

	}

}
