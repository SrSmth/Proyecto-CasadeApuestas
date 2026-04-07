package co.edu.unbosque.model.persistence;


import java.util.ArrayList;



import co.edu.unbosque.model.GamblerDTO;

public class GamblerDAO implements CRUDOperation {

	private ArrayList<GamblerDTO> listGamblers;
	public final String FILENAME = "datoscasadeapuestas.csv";
	public final String SERIAL_FILENAME = "apostadores.dat";

	public GamblerDAO() {

		if (FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME) != null) {
			Object temp = FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME);
			@SuppressWarnings("unchecked")
			ArrayList<GamblerDTO> temp2 = (ArrayList<GamblerDTO>) temp;
			listGamblers = temp2;
		} else {
			listGamblers = new ArrayList<>();
		}

	}

	public void writeSerializable() {
		FileHandler.serializableOpenAndWriteFile(SERIAL_FILENAME, listGamblers);
	}



	@Override
	public void create(String... args) {

		
		GamblerDTO newGambler = new GamblerDTO();
		newGambler.setFullName(args[0]);
		newGambler.setIdentificationNumber(Long.parseLong(args[1]));
		newGambler.setHeadquarter(args[2]);
		newGambler.setAddress(args[3]);
		newGambler.setPhoneNumber(Long.parseLong(args[4]));
		newGambler.setUser(args[5]);
		newGambler.setPassword(args[6]);
		listGamblers.add(newGambler);


		writeSerializable();
	}

	@Override
	public boolean update(int index, String... newData) {

		if (index < 0 || index >= listGamblers.size()) {
			return false;
		} else {

			if (!newData[0].isBlank() || !newData[0].isEmpty()) {

				listGamblers.get(index).setFullName(newData[0]);

			}
			if (!newData[1].isBlank() || !newData[1].isEmpty() || !newData[1].equals("")) {
				try {
					listGamblers.get(index).setIdentificationNumber(Long.parseLong(newData[1]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}

			if (!newData[2].isBlank() || !newData[2].isEmpty()) {

				listGamblers.get(index).setHeadquarter(newData[2]);

			}

			if (!newData[3].isBlank() || !newData[3].isEmpty()) {

				listGamblers.get(index).setAddress(newData[3]);

			}
			if (!newData[4].isBlank() || !newData[4].isEmpty() || !newData[4].equals("")) {
				try {
					listGamblers.get(index).setPhoneNumber(Long.parseLong(newData[4]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}

			if (!newData[5].isBlank() || !newData[5].isEmpty()) {

				listGamblers.get(index).setUser(newData[5]);

			}
			if (!newData[6].isBlank() || !newData[6].isEmpty()) {

				listGamblers.get(index).setPassword(newData[6]);

			}

			writeSerializable();
			return true;
		}

	}

	public String readAll() {
		String temp = "";
		int index = 0;
		for (GamblerDTO s : listGamblers) {
			temp += index + ". " + s.toString();
			index++;
		}
		return temp;
	}

	public boolean delete(int index) {
		if (index < 0 || index >= listGamblers.size()) {
			return false;
		} else {
			listGamblers.remove(index);
			writeSerializable();
			return true;
		}
	}

	public int login(String... args) {

		String user = args[0];
		String password = args[1];
		for (int i = 0; i < listGamblers.size(); i++) {

			if (listGamblers.get(i).getUser() != null && listGamblers.get(i).getPassword() != null) {

				if (listGamblers.get(i).getUser().equals(user) && listGamblers.get(i).getPassword().equals(password)) {

					return i;

				}
			}
		}
		return -1;

	}

	public String readByHeadquarter(String... args) {
		String temp = "";

		for (int i = 0; i < listGamblers.size(); i++) {
			GamblerDTO s = listGamblers.get(i);
			if (listGamblers.get(i).getHeadquarter().equals(args[0])) {

				temp += i + ". " + s.toString();
			}

		}

		return temp;
	}

}
