package co.edu.unbosque.model.persistence;

import java.time.LocalDate;
import java.util.ArrayList;

import co.edu.unbosque.model.BalotoDTO;

import co.edu.unbosque.model.GamblerDTO;
import co.edu.unbosque.model.HeadquarterDTO;

public class BalotoDAO implements CRUDOperationToBet {

	private ArrayList<BalotoDTO> listBaloto;
	private ArrayList<GamblerDTO> copyListGambler;
	private ArrayList<HeadquarterDTO> copyHeadquarters;
	public final String SERIAL_FILENAME = "apuestas-baloto.dat";

	public BalotoDAO() {
		copyHeadquarters = new ArrayList<>();
		copyListGambler = new ArrayList<>();
		listBaloto = new ArrayList<>();

		if (FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME) != null) {
			Object temp = FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME);
			@SuppressWarnings("unchecked")
			ArrayList<BalotoDTO> temp2 = (ArrayList<BalotoDTO>) temp;
			listBaloto = temp2;
		} else {
			listBaloto = new ArrayList<>();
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
		FileHandler.serializableOpenAndWriteFile(SERIAL_FILENAME, listBaloto);
	}

	@Override
	public void create(int index, String... args) {

		updateCopy();

		BalotoDTO newBaloto = new BalotoDTO();

		String tempHead = copyListGambler.get(index).getHeadquarter();
		for (int i = 0; i < copyHeadquarters.size(); i++) {
			if (copyHeadquarters.get(i).getNameHeadquarters().equals(tempHead)) {
				newBaloto.setNameHeadquarters(copyHeadquarters.get(i).getNameHeadquarters());
				break;
			}
		}

		newBaloto.setIdentificationNumber(copyListGambler.get(index).getIdentificationNumber());

		LocalDate today = LocalDate.now();
		newBaloto.setBetDay(today);
		newBaloto.setBetValue(Double.parseDouble(args[0]));
		newBaloto.setWinBet(false);
		newBaloto.setNumber1(Integer.parseInt(args[1]));
		newBaloto.setNumber2(Integer.parseInt(args[2]));
		newBaloto.setNumber3(Integer.parseInt(args[3]));
		newBaloto.setNumber4(Integer.parseInt(args[4]));
		newBaloto.setNumber5(Integer.parseInt(args[5]));
		newBaloto.setNumber6(Integer.parseInt(args[6]));

		listBaloto.add(newBaloto);

		writeSerializable();

	}

	public BalotoDTO createForPolymorphism(int index, String... args) {

		updateCopy();

		BalotoDTO newBaloto = new BalotoDTO();

		String tempHead = copyListGambler.get(index).getHeadquarter();
		for (int i = 0; i < copyHeadquarters.size(); i++) {
			if (copyHeadquarters.get(i).getNameHeadquarters().equals(tempHead)) {
				newBaloto.setNameHeadquarters(copyHeadquarters.get(i).getNameHeadquarters());
				break;
			}
		}

		newBaloto.setIdentificationNumber(copyListGambler.get(index).getIdentificationNumber());

		LocalDate today = LocalDate.now();
		newBaloto.setBetDay(today);
		newBaloto.setBetValue(Double.parseDouble(args[0]));
		newBaloto.setWinBet(false);
		newBaloto.setNumber1(Integer.parseInt(args[1]));
		newBaloto.setNumber2(Integer.parseInt(args[2]));
		newBaloto.setNumber3(Integer.parseInt(args[3]));
		newBaloto.setNumber4(Integer.parseInt(args[4]));
		newBaloto.setNumber5(Integer.parseInt(args[5]));
		newBaloto.setNumber6(Integer.parseInt(args[6]));

		return newBaloto;
	}

	public boolean updateForGambler(int indexGambler, int index, String... newData) {

		updateCopy();

		if (index < 0 || index >= listBaloto.size()) {
			return false;
		} else if (copyListGambler.get(indexGambler).getIdentificationNumber() != listBaloto.get(index)
				.getIdentificationNumber()) {
			return false;
		} else {

			LocalDate today = LocalDate.now();
			listBaloto.get(index).setBetDay(today);

			if (!newData[0].isBlank() || !newData[0].isEmpty() || !newData[0].equals("")) {
				try {
					listBaloto.get(index).setBetValue(Double.parseDouble(newData[1]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}
			}

			if (!newData[1].isBlank() || !newData[1].isEmpty() || !newData[1].equals("")) {
				try {
					listBaloto.get(index).setNumber1(Integer.parseInt(newData[1]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[2].isBlank() || !newData[2].isEmpty() || !newData[2].equals("")) {
				try {
					listBaloto.get(index).setNumber2(Integer.parseInt(newData[2]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[3].isBlank() || !newData[3].isEmpty() || !newData[3].equals("")) {
				try {
					listBaloto.get(index).setNumber3(Integer.parseInt(newData[3]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[4].isBlank() || !newData[4].isEmpty() || !newData[4].equals("")) {
				try {
					listBaloto.get(index).setNumber4(Integer.parseInt(newData[4]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[5].isBlank() || !newData[5].isEmpty() || !newData[5].equals("")) {
				try {
					listBaloto.get(index).setNumber5(Integer.parseInt(newData[5]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[6].isBlank() || !newData[6].isEmpty() || !newData[6].equals("")) {
				try {
					listBaloto.get(index).setNumber6(Integer.parseInt(newData[6]));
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
		if (index < 0 || index >= listBaloto.size()) {
			return false;
		} else {
			listBaloto.remove(index);
			writeSerializable();
			return true;
		}
	}

	public String betForClientAndHeadquarter(int index, String... args) {
		updateCopy();
		String content = "";

		for (int i = 0; i < listBaloto.size(); i++) {
			BalotoDTO s = listBaloto.get(i);

			if (copyListGambler.get(index).getIdentificationNumber() == listBaloto.get(i).getIdentificationNumber()
					&& args[0].equals(listBaloto.get(i).getNameHeadquarters())) {
				content += s.toString();
			}
		}
		return content;

	}

	@Override
	public String readAll() {

		updateCopy();
		String content = "";
		for (BalotoDTO s : listBaloto) {
			content += s.toString();
		}

		return content;
	}

	public int betTypeGame() {

		updateCopy();

		int totalTypeGame = listBaloto.size() + 1;

		return totalTypeGame;
	}

	@Override
	public boolean update(int index, String... newData) {

		updateCopy();

		if (index < 0 || index >= listBaloto.size()) {
			return false;
		} else {

			LocalDate today = LocalDate.now();
			listBaloto.get(index).setBetDay(today);

			if (!newData[0].isBlank() || !newData[0].isEmpty() || !newData[0].equals("")) {
				try {
					listBaloto.get(index).setBetValue(Double.parseDouble(newData[1]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}
			}

			if (!newData[1].isBlank() || !newData[1].isEmpty() || !newData[1].equals("")) {
				try {
					listBaloto.get(index).setNumber1(Integer.parseInt(newData[1]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[2].isBlank() || !newData[2].isEmpty() || !newData[2].equals("")) {
				try {
					listBaloto.get(index).setNumber2(Integer.parseInt(newData[2]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[3].isBlank() || !newData[3].isEmpty() || !newData[3].equals("")) {
				try {
					listBaloto.get(index).setNumber3(Integer.parseInt(newData[3]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[4].isBlank() || !newData[4].isEmpty() || !newData[4].equals("")) {
				try {
					listBaloto.get(index).setNumber4(Integer.parseInt(newData[4]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[5].isBlank() || !newData[5].isEmpty() || !newData[5].equals("")) {
				try {
					listBaloto.get(index).setNumber5(Integer.parseInt(newData[5]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[6].isBlank() || !newData[6].isEmpty() || !newData[6].equals("")) {
				try {
					listBaloto.get(index).setNumber6(Integer.parseInt(newData[6]));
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

		if (index < 0 || index >= listBaloto.size()) {
			return false;
		} else if (copyListGambler.get(indexGambler).getIdentificationNumber() != listBaloto.get(index)
				.getIdentificationNumber()) {
			return false;
		} else {
			listBaloto.remove(index);
			writeSerializable();
			return true;
		}
	}

	@Override
	public String readByGamblerFull(int indexGambler) {
		updateCopy();

		String content = "";
		for (int i = 0; i < listBaloto.size(); i++) {
			BalotoDTO s = listBaloto.get(i);
			if (copyListGambler.get(indexGambler).getIdentificationNumber() == s.getIdentificationNumber()) {
				content += i + ". " + s.toStringFull();

			}
		}
		return content;
	}

	@Override
	public String readByGamblerExceptWin(int indexGambler) {
		updateCopy();

		String content = "";
		for (int i = 0; i < listBaloto.size(); i++) {
			BalotoDTO s = listBaloto.get(i);
			if (copyListGambler.get(indexGambler).getIdentificationNumber() == s.getIdentificationNumber()) {
				content += i + ". " + s.toStringExceptWin();

			}
		}
		return content;
	}

	public void updateCopy() {
		if (FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME) != null) {
			Object temp = FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME);
			@SuppressWarnings("unchecked")
			ArrayList<BalotoDTO> temp2 = (ArrayList<BalotoDTO>) temp;
			listBaloto = temp2;
		} else {
			listBaloto = new ArrayList<>();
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

	@Override
	public String readByGambler(int index) {
		updateCopy();

		String content = "";
		for (int i = 0; i < listBaloto.size(); i++) {
			BalotoDTO s = listBaloto.get(i);
			if (copyListGambler.get(index).getIdentificationNumber() == s.getIdentificationNumber()) {
				content += i + ". " + s.toString();

			}
		}
		return content;
	}

}
