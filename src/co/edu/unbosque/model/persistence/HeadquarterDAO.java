package co.edu.unbosque.model.persistence;

import java.util.ArrayList;
import co.edu.unbosque.model.HeadquarterDTO;

public class HeadquarterDAO implements CRUDOperation {

	private ArrayList<HeadquarterDTO> listHeadquarters;
	public final String SERIAL_FILENAME = "sedes.dat";

	public HeadquarterDAO() {
		listHeadquarters = new ArrayList<>();

		if (FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME) != null) {
			Object temp = FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME);
			@SuppressWarnings("unchecked")
			ArrayList<HeadquarterDTO> temp2 = (ArrayList<HeadquarterDTO>) temp;
			listHeadquarters = temp2;
		} else {
			listHeadquarters = new ArrayList<>();
		}
		// TODO Auto-generated constructor stub
	}

	public void writeSerializable() {
		FileHandler.serializableOpenAndWriteFile(SERIAL_FILENAME, listHeadquarters);
	}

	@Override
	public void create(String... args) {

		HeadquarterDTO newHeadquarter = new HeadquarterDTO();

		newHeadquarter.setNameHeadquarters(args[0]);
		newHeadquarter.setLocation(args[1]);
		newHeadquarter.setEmployeeNumber(Integer.parseInt(args[2]));
		newHeadquarter.setBudget(Double.parseDouble(args[3]));
		listHeadquarters.add(newHeadquarter);

		writeSerializable();

	}

	@Override
	public boolean update(int index, String... newData) {

		if (index < 0 || index >= listHeadquarters.size()) {
			return false;
		} else {

			if (!newData[0].isBlank() || !newData[0].isEmpty()) {

				listHeadquarters.get(index).setNameHeadquarters(newData[0]);

				if (!newData[1].isBlank() || !newData[1].isEmpty()) {

					listHeadquarters.get(index).setLocation(newData[1]);

				}
				if (!newData[2].isBlank() || !newData[2].isEmpty() || !newData[2].equals("")) {
					try {
						listHeadquarters.get(index).setEmployeeNumber(Integer.parseInt(newData[2]));
					} catch (NumberFormatException e) {
						e.printStackTrace();
					}

				}
				if (!newData[3].isBlank() || !newData[3].isEmpty() || !newData[3].equals("")) {
					try {
						listHeadquarters.get(index).setBudget(Double.parseDouble(newData[3]));
					} catch (NumberFormatException e) {
						e.printStackTrace();
					}

				}

			}
			writeSerializable();
			return true;
		}
	}

	public boolean delete(int index) {
		if (index < 0 || index >= listHeadquarters.size()) {
			return false;
		} else {
			listHeadquarters.remove(index);
			writeSerializable();
			return true;
		}
	}

	public String readAll() {
		int index = 0;
		String temp = "";
		for (HeadquarterDTO s : listHeadquarters) {
			temp += index + ". " + s.toString();
			index++;
		}
		return temp;
	}
}
