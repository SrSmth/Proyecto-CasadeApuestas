package co.edu.unbosque.model.persistence;

import java.time.LocalDate;
import java.util.ArrayList;

import co.edu.unbosque.model.ChanceDTO;
import co.edu.unbosque.model.GamblerDTO;
import co.edu.unbosque.model.HeadquarterDTO;

public class ChanceDAO implements CRUDOperationToBet {

	private ArrayList<ChanceDTO> listChance;
	private ArrayList<GamblerDTO> copyListGambler;
	private ArrayList<HeadquarterDTO> copyHeadquarters;

	public final String SERIAL_FILENAME = "apuestas-chance.dat";

	public ChanceDAO() {

		copyHeadquarters = new ArrayList<>();
		copyListGambler = new ArrayList<>();
		listChance = new ArrayList<>();

		if (FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME) != null) {
			Object temp = FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME);
			@SuppressWarnings("unchecked")
			ArrayList<ChanceDTO> temp2 = (ArrayList<ChanceDTO>) temp;
			listChance = temp2;
		} else {
			listChance = new ArrayList<>();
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
		FileHandler.serializableOpenAndWriteFile(SERIAL_FILENAME, listChance);
	}

	@Override
	public void create(int index, String... args) {
		updateCopy();

		ChanceDTO newChance = new ChanceDTO();

		String tempHead = copyListGambler.get(index).getHeadquarter();
		for (int i = 0; i < copyHeadquarters.size(); i++) {
			if (copyHeadquarters.get(i).getNameHeadquarters().equals(tempHead)) {
				newChance.setNameHeadquarters(copyHeadquarters.get(i).getNameHeadquarters());
				break;
			}
		}

		newChance.setIdentificationNumber(copyListGambler.get(index).getIdentificationNumber());// TODO Auto-generated
																								// method stub

		LocalDate today = LocalDate.now();
		newChance.setBetDay(today);
		newChance.setBetValue(Double.parseDouble(args[0]));
		newChance.setWinBet(false);
		newChance.setLoteria(args[1]);
		newChance.setNumber1(Integer.parseInt(args[2]));
		newChance.setNumber2(Integer.parseInt(args[3]));
		newChance.setNumber3(Integer.parseInt(args[4]));
		newChance.setNumber4(Integer.parseInt(args[5]));

		listChance.add(newChance);
		writeSerializable();
	}
	
	public ChanceDTO createForPolymorphism (int index, String... args) {
		updateCopy();

		ChanceDTO newChance = new ChanceDTO();

		String tempHead = copyListGambler.get(index).getHeadquarter();
		for (int i = 0; i < copyHeadquarters.size(); i++) {
			if (copyHeadquarters.get(i).getNameHeadquarters().equals(tempHead)) {
				newChance.setNameHeadquarters(copyHeadquarters.get(i).getNameHeadquarters());
				break;
			}
		}

		newChance.setIdentificationNumber(copyListGambler.get(index).getIdentificationNumber());// TODO Auto-generated
																								// method stub

		LocalDate today = LocalDate.now();
		newChance.setBetDay(today);
		newChance.setBetValue(Double.parseDouble(args[0]));
		newChance.setWinBet(false);
		newChance.setLoteria(args[1]);
		newChance.setNumber1(Integer.parseInt(args[2]));
		newChance.setNumber2(Integer.parseInt(args[3]));
		newChance.setNumber3(Integer.parseInt(args[4]));
		newChance.setNumber4(Integer.parseInt(args[5]));

		return newChance;
	}

	public boolean update(int index, String... newData) {
		updateCopy();
		if (index < 0 || index >= listChance.size()) {
			return false;
		} else {

			LocalDate today = LocalDate.now();
			listChance.get(index).setBetDay(today);

			if (!newData[0].isBlank() || !newData[0].isEmpty() || !newData[0].equals("")) {
				try {
					listChance.get(index).setBetValue(Double.parseDouble(newData[1]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}
			}
			if (!newData[1].isBlank() || !newData[1].isEmpty()) {

				listChance.get(index).setLoteria(newData[1]);

			}
			if (!newData[2].isBlank() || !newData[2].isEmpty() || !newData[2].equals("")) {
				try {
					listChance.get(index).setNumber1(Integer.parseInt(newData[2]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[3].isBlank() || !newData[3].isEmpty() || !newData[3].equals("")) {
				try {
					listChance.get(index).setNumber2(Integer.parseInt(newData[3]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[4].isBlank() || !newData[4].isEmpty() || !newData[4].equals("")) {
				try {
					listChance.get(index).setNumber3(Integer.parseInt(newData[4]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[5].isBlank() || !newData[5].isEmpty() || !newData[5].equals("")) {
				try {
					listChance.get(index).setNumber3(Integer.parseInt(newData[5]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			writeSerializable();
			return true;
		}
	}

	@Override
	public String readAll() {
		updateCopy();
		String temp = "";
		int index = 0;
		for (ChanceDTO s : listChance) {
			temp += index + ". " + s.toString();
			index++;
		}
		return temp;
	}

	public boolean delete(int index) {
		updateCopy();
		if (index < 0 || index >= listChance.size()) {
			return false;
		} else {
			listChance.remove(index);
			writeSerializable();
			return true;
		}

	}

	@Override
	public boolean updateForGambler(int indexGambler, int index, String... newData) {
		updateCopy();
		if (index < 0 || index >= listChance.size()) {
			return false;
		} else if (copyListGambler.get(indexGambler).getIdentificationNumber() != listChance.get(index)
				.getIdentificationNumber()) {
			return false;
		} else {

			LocalDate today = LocalDate.now();
			listChance.get(index).setBetDay(today);

			if (!newData[0].isBlank() || !newData[0].isEmpty() || !newData[0].equals("")) {
				try {
					listChance.get(index).setBetValue(Double.parseDouble(newData[1]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}
			}
			if (!newData[1].isBlank() || !newData[1].isEmpty()) {

				listChance.get(index).setLoteria(newData[1]);

			}
			if (!newData[2].isBlank() || !newData[2].isEmpty() || !newData[2].equals("")) {
				try {
					listChance.get(index).setNumber1(Integer.parseInt(newData[2]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[3].isBlank() || !newData[3].isEmpty() || !newData[3].equals("")) {
				try {
					listChance.get(index).setNumber2(Integer.parseInt(newData[3]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[4].isBlank() || !newData[4].isEmpty() || !newData[4].equals("")) {
				try {
					listChance.get(index).setNumber3(Integer.parseInt(newData[4]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[5].isBlank() || !newData[5].isEmpty() || !newData[5].equals("")) {
				try {
					listChance.get(index).setNumber3(Integer.parseInt(newData[5]));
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

		if (index < 0 || index >= listChance.size()) {
			return false;
		} else if (copyListGambler.get(indexGambler).getIdentificationNumber() != listChance.get(index)
				.getIdentificationNumber()) {
			return false;
		} else {
			listChance.remove(index);
			writeSerializable();
			return true;
		}
	}

	@Override
	public String readByGambler(int index) {
		updateCopy();

		String content = "";
		for (int i = 0; i < listChance.size(); i++) {
			ChanceDTO s = listChance.get(i);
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
		for (int i = 0; i < listChance.size(); i++) {
			ChanceDTO s = listChance.get(i);
			if (copyListGambler.get(indexGambler).getIdentificationNumber() == s.getIdentificationNumber()) {
				content += i + ". " + s.toStringFull();

			}
		}
		return content;
	}

	@Override
	public String readByGamblerExceptWin(int indexGambler) {
		String content = "";
		for (int i = 0; i < listChance.size(); i++) {
			ChanceDTO s = listChance.get(i);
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

		for (int i = 0; i < listChance.size(); i++) {
			ChanceDTO s = listChance.get(i);

			if (copyListGambler.get(index).getIdentificationNumber() == listChance.get(i).getIdentificationNumber()
					&& args[0].equals(listChance.get(i).getNameHeadquarters())) {
				content += s.toString();
			}
		}
		return content;
	}

	@Override
	public int betTypeGame() {
		updateCopy();

		int totalTypeGame = listChance.size() + 1;

		return totalTypeGame;
	}

	@Override
	public void updateCopy() {
		if (FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME) != null) {
			Object temp = FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME);
			@SuppressWarnings("unchecked")
			ArrayList<ChanceDTO> temp2 = (ArrayList<ChanceDTO>) temp;
			listChance = temp2;
		} else {
			listChance = new ArrayList<>();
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
