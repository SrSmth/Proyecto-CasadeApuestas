package co.edu.unbosque.model.persistence;

import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Properties;

import co.edu.unbosque.model.BettingHouseDTO;

public class BettingHouseDAO implements CRUDOperation {

	private ArrayList<BettingHouseDTO> listBettingHouse;
	public final String SERIAL_FILENAME = "casaapuestas.dat";
	private Properties prop;

	public BettingHouseDAO() {

		prop = new Properties();

		if (FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME) != null) {
			Object temp = FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME);
			@SuppressWarnings("unchecked")
			ArrayList<BettingHouseDTO> temp2 = (ArrayList<BettingHouseDTO>) temp;
			listBettingHouse = temp2;
		} else {
			listBettingHouse = new ArrayList<>();
		}

	}

	public void writeSerializable() {
		FileHandler.serializableOpenAndWriteFile(SERIAL_FILENAME, listBettingHouse);
	}

	
	
	

	int i = 1;

	@Override
	public void create(String... args) {

		try {
			prop.load(new BufferedReader(new FileReader("src/co/edu/unbosque/model/persistence/config.properties")));
		} catch (IOException e) {
		
			e.printStackTrace();
		}

		BettingHouseDTO newHouse = new BettingHouseDTO();
		newHouse.setName(args[0]);
		newHouse.setNumberHeadquarters(Integer.parseInt(args[1]));
		newHouse.setTotalBudget(Double.parseDouble(args[2]));
		listBettingHouse.add(newHouse);

		prop.setProperty("casadeapuestas.crear.nombre" + i, newHouse.getName());
		prop.setProperty("casadeapuestas.crear.numerodesedes" + i, Integer.toString(newHouse.getNumberHeadquarters()));
		prop.setProperty("casadeapuestas.crear.presupuesto" + i, Double.toString(newHouse.getTotalBudget()));

		i++;

		try (FileOutputStream archivoOutput = new FileOutputStream(
				"src/co/edu/unbosque/model/persistence/config.properties")) {
			prop.store(archivoOutput, null);
		} catch (IOException e) {

		}
	
		writeSerializable();
	}

	public void updateDinero(double presupuesto) {
		double perdidas = 1000;
		double newPresupuesto = (presupuesto - perdidas) / listBettingHouse.get(0).getNumberHeadquarters();

		for (int i = 0; i < listBettingHouse.get(i).getNumberHeadquarters(); i++) {
			listBettingHouse.get(i).setTotalBudget(newPresupuesto);
		}

	}

	@Override
	public boolean update(int index, String... newData) {

		try {
			prop.load(new BufferedReader(new FileReader("src/co/edu/unbosque/model/persistence/config.properties")));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		if (index < 0 || index >= listBettingHouse.size()) {
			return false;
		} else {
			if (!newData[0].isBlank() || !newData[0].isEmpty()) {
				listBettingHouse.get(index).setName(newData[0]);
				prop.setProperty("casadeapuestas.crear.nombre" + (index + 1), newData[0]);
			}
			if (!newData[1].isBlank() || !newData[1].isEmpty() || !newData[1].equals("")) {
				try {
					listBettingHouse.get(index).setNumberHeadquarters(Integer.parseInt(newData[1]));
					prop.setProperty("casadeapuestas.crear.numerodesedes" + (index + 1), newData[1]);
				} catch (NumberFormatException e) {

				}
			}
			if (!newData[2].isBlank() || !newData[2].isEmpty() || !newData[2].equals("")) {
				try {
					listBettingHouse.get(index).setTotalBudget(Double.parseDouble(newData[2]));
					prop.setProperty("casadeapuestas.crear.presupuesto" + (index + 1), newData[2]);
				} catch (NumberFormatException e) {

				}
			}

			
			writeSerializable();
			return true;
		}

	}
	
	
	public String readAll() {
		int index = 0;
		String content ="";
		for (BettingHouseDTO s : listBettingHouse) {
			content += index+". "+s.toString();
		index ++;
		}		
		return content;
	}

	
	public int numberHeadquarter() {
		int numberHeadquarter = listBettingHouse.get(0).getNumberHeadquarters();
		return numberHeadquarter;
	}

	

	@Override
	public boolean delete(int index) {
		if(index < 0 || index > listBettingHouse.size()) {
			return false;
		} else {
			listBettingHouse.remove(index);
			writeSerializable();
			return true;
		}
	}
	
	public boolean loginAdmin(String ...args) {
		if(args[0].equals("Admin") && args[1].equals("admin132")) {
			return true;
		} else {
			return false;
		}
	}
}
