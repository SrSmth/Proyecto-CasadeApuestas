package co.edu.unbosque.model.persistence;

import java.time.LocalDate;
import java.util.ArrayList;


import co.edu.unbosque.model.GamblerDTO;
import co.edu.unbosque.model.HeadquarterDTO;
import co.edu.unbosque.model.LoteriaDTO;

public class LoteriaDAO implements CRUDOperationToBet {

	private ArrayList<LoteriaDTO> listLoteria;
	private ArrayList<GamblerDTO> copyListGambler;
	private ArrayList<HeadquarterDTO> copyHeadquarters;
	public final String SERIAL_FILENAME = "apuestas-loteria.dat";

	public LoteriaDAO() {

		listLoteria = new ArrayList<>();
		copyHeadquarters = new ArrayList<>();
		copyListGambler = new ArrayList<>();

		if (FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME) != null) {
			Object temp = FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME);
			@SuppressWarnings("unchecked")
			ArrayList<LoteriaDTO> temp2 = (ArrayList<LoteriaDTO>) temp;
			listLoteria = temp2;
		} else {
			listLoteria = new ArrayList<>();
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
		FileHandler.serializableOpenAndWriteFile(SERIAL_FILENAME, listLoteria);
	}

	@Override
	public void create(int index, String... args) {
		updateCopy();
		LoteriaDTO newLoteria = new LoteriaDTO();

		String tempHead = copyListGambler.get(index).getHeadquarter();
		for (int i = 0; i < copyHeadquarters.size(); i++) {
			if (copyHeadquarters.get(i).getNameHeadquarters().equals(tempHead)) {
				newLoteria.setNameHeadquarters(copyHeadquarters.get(i).getNameHeadquarters());
				break;
			}
		}

		newLoteria.setIdentificationNumber(copyListGambler.get(index).getIdentificationNumber());

		LocalDate today = LocalDate.now();
		newLoteria.setBetDay(today);
		newLoteria.setBetValue(Double.parseDouble(args[0]));
		newLoteria.setWinBet(false);
		newLoteria.setLoteria(args[1]);
		newLoteria.setTicketNumber(Integer.parseInt(args[2]));
		newLoteria.setSerieNumber(Integer.parseInt(args[3]));

		listLoteria.add(newLoteria);
		writeSerializable();

	}

	public LoteriaDTO createForPolymorphism(int index, String... args) {
		updateCopy();
		LoteriaDTO newLoteria = new LoteriaDTO();

		String tempHead = copyListGambler.get(index).getHeadquarter();
		for (int i = 0; i < copyHeadquarters.size(); i++) {
			if (copyHeadquarters.get(i).getNameHeadquarters().equals(tempHead)) {
				newLoteria.setNameHeadquarters(copyHeadquarters.get(i).getNameHeadquarters());
				break;
			}
		}

		newLoteria.setIdentificationNumber(copyListGambler.get(index).getIdentificationNumber());

		LocalDate today = LocalDate.now();
		newLoteria.setBetDay(today);
		newLoteria.setBetValue(Double.parseDouble(args[0]));
		newLoteria.setWinBet(false);
		newLoteria.setLoteria(args[1]);
		newLoteria.setTicketNumber(Integer.parseInt(args[2]));
		newLoteria.setSerieNumber(Integer.parseInt(args[3]));

		return newLoteria;

	}

	@Override
	public boolean update(int index, String... newData) {
		updateCopy();
		if (index < 0 || index >= listLoteria.size()) {
			return false;
		} else {

			LocalDate today = LocalDate.now();
			listLoteria.get(index).setBetDay(today);

			if (!newData[0].isBlank() || !newData[0].isEmpty() || !newData[0].equals("")) {
				try {
					listLoteria.get(index).setBetValue(Double.parseDouble(newData[1]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}
			}
			if (!newData[1].isBlank() || !newData[1].isEmpty()) {

				listLoteria.get(index).setLoteria(newData[1]);

			}
			if (!newData[2].isBlank() || !newData[2].isEmpty() || !newData[2].equals("")) {
				try {
					listLoteria.get(index).setTicketNumber(Integer.parseInt(newData[2]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[3].isBlank() || !newData[3].isEmpty() || !newData[3].equals("")) {
				try {
					listLoteria.get(index).setSerieNumber(Integer.parseInt(newData[3]));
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
		if (index < 0 || index >= listLoteria.size()) {
			return false;
		} else {
			listLoteria.remove(index);
			writeSerializable();
			return true;
		}
	}

	@Override
	public String readAll() {
		updateCopy();
		int index = 0;
		String content = "";
		for (LoteriaDTO s : listLoteria) {
			content += index + ". " + s.toString();
			index++;

		}
		return content;
	}

	@Override
	public boolean updateForGambler(int indexGambler, int index, String... newData) {
		updateCopy();
		if (index < 0 || index >= listLoteria.size()) {
			return false;
		} else if (copyListGambler.get(indexGambler).getIdentificationNumber() != listLoteria.get(index)
				.getIdentificationNumber()) {
			return false;
		} else {

			LocalDate today = LocalDate.now();
			listLoteria.get(index).setBetDay(today);

			if (!newData[0].isBlank() || !newData[0].isEmpty() || !newData[0].equals("")) {
				try {
					listLoteria.get(index).setBetValue(Double.parseDouble(newData[1]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}
			}
			if (!newData[1].isBlank() || !newData[1].isEmpty()) {

				listLoteria.get(index).setLoteria(newData[1]);

			}
			if (!newData[2].isBlank() || !newData[2].isEmpty() || !newData[2].equals("")) {
				try {
					listLoteria.get(index).setTicketNumber(Integer.parseInt(newData[2]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[3].isBlank() || !newData[3].isEmpty() || !newData[3].equals("")) {
				try {
					listLoteria.get(index).setSerieNumber(Integer.parseInt(newData[3]));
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

		if (index < 0 || index >= listLoteria.size()) {
			return false;
		} else if (copyListGambler.get(indexGambler).getIdentificationNumber() != listLoteria.get(index)
				.getIdentificationNumber()) {
			return false;
		} else {
			listLoteria.remove(index);
			writeSerializable();
			return true;
		}
	}

	@Override
	public String readByGambler(int index) {
		updateCopy();
		
		String content = "";
		for (int i = 0; i < listLoteria.size(); i++) {
			LoteriaDTO s = listLoteria.get(i);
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
		for (int i = 0; i < listLoteria.size(); i++) {
			LoteriaDTO s = listLoteria.get(i);
			if (copyListGambler.get(indexGambler).getIdentificationNumber() == s.getIdentificationNumber()) {
				content += i + ". " + s.toStringFull();

			}
		}
		return content;
	}

	@Override
	public String readByGamblerExceptWin(int indexGambler) {
		String content = "";
		for (int i = 0; i < listLoteria.size(); i++) {
			LoteriaDTO s = listLoteria.get(i);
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

		for (int i = 0; i < listLoteria.size(); i++) {
			LoteriaDTO s = listLoteria.get(i);

			if (copyListGambler.get(index).getIdentificationNumber() == listLoteria.get(i).getIdentificationNumber()
					&& args[0].equals(listLoteria.get(i).getNameHeadquarters())) {
				content += s.toString();
			}
		}
		return content;
	}

	@Override
	public int betTypeGame() {
		updateCopy();

		int totalTypeGame = listLoteria.size() + 1;

		return totalTypeGame;
	}

	@Override
	public void updateCopy() {
		if (FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME) != null) {
			Object temp = FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME);
			@SuppressWarnings("unchecked")
			ArrayList<LoteriaDTO> temp2 = (ArrayList<LoteriaDTO>) temp;
			listLoteria = temp2;
		} else {
			listLoteria = new ArrayList<>();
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
