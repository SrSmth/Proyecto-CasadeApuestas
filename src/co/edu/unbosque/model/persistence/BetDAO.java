package co.edu.unbosque.model.persistence;


import java.time.LocalDate;

import java.util.ArrayList;

import co.edu.unbosque.model.BetDTO;

import co.edu.unbosque.model.GamblerDTO;



public class BetDAO implements CRUDOperation {

	private ArrayList<BetDTO> listBets;
	private ArrayList<GamblerDTO> copyListGambler;

	
	public final String SERIAL_FILENAME = "apuestas.dat";

	public BetDAO() {

		listBets = new ArrayList<>();

		copyListGambler = new ArrayList<>();

		if (FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME) != null) {
			Object temp = FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME);
			@SuppressWarnings("unchecked")
			ArrayList<BetDTO> temp2 = (ArrayList<BetDTO>) temp;
			listBets = temp2;
		} else {
			listBets = new ArrayList<>();
		}
		if (FileHandler.serializableOpenAndReadFile("apostadores.dat") != null) {
			Object temp3 = FileHandler.serializableOpenAndReadFile("apostadores.dat");
			@SuppressWarnings("unchecked")
			ArrayList<GamblerDTO> temp4 = (ArrayList<GamblerDTO>) temp3;
			copyListGambler = temp4;
		} else {
			copyListGambler = new ArrayList<>();
		}

	
	}

	public void writeSerializable() {
		FileHandler.serializableOpenAndWriteFile(SERIAL_FILENAME, listBets);
	}

	
	
	
	

	public void createObject(Object o) {
		listBets.add((BetDTO) o);

		writeSerializable();
	}
	
	
	@Override
	public void create(String... args) {
	
		
		updateCopy();
		
		BetDTO newBet = new BetDTO();
		
		newBet.setNameHeadquarters(args[0]);
		newBet.setIdentificationNumber(Long.parseLong(args[1]));
		LocalDate today = LocalDate.now();
		newBet.setBetDay(today);
		newBet.setBetValue(Double.parseDouble(args[3]));
		newBet.setWinBet(false);
		
		listBets.add(newBet);
		writeSerializable();
	}


	@Override
	public boolean update(int index, String... newData) {

		if (index < 0 || index >= listBets.size()) {
			return false;
		} else {

			LocalDate today = LocalDate.now();
			listBets.get(index).setBetDay(today);

			if (!newData[0].isBlank() || !newData[0].isEmpty() || !newData[0].equals("")) {
				try {
					listBets.get(index).setBetValue(Double.parseDouble(newData[1]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}
			}

			writeSerializable();
			return true;
		}
	}

	public boolean delete(int index) {
		// TODO Auto-generated method stub
		return false;
	}

	public String readAll() {
		String content = "";
		for (BetDTO s : listBets) {
			content += s.toString();
		}
		return content;
	}
	
	
	
	
	public double totalValueGambler(int index) {
		
		updateCopy();
		double value = 0;
		for (int i = 0; i < listBets.size(); i++) {
			if(copyListGambler.get(index).getIdentificationNumber() == listBets.get(i).getIdentificationNumber()) {
				value += listBets.get(i).getBetValue(); 
			}
		}
		return value;
	}
	
	public String totalBetHeadquarter(String ...args) {
		
		updateCopy();
		
		int totalBet = 0;
		
		for (int i = 0; i < listBets.size(); i++) {
			
			
			if(listBets.get(i).getNameHeadquarters().equals(args[0])) {
				
				totalBet ++;
			}
			
			
		}
		String total = Integer.toString(totalBet);
		
		
		return "El valor total de apuestas: "+total;
		
	}
	
	
	

	
	
	
	
	public void updateCopy() {
		if (FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME) != null) {
			Object temp = FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME);
			@SuppressWarnings("unchecked")
			ArrayList<BetDTO> temp2 = (ArrayList<BetDTO>) temp;
			listBets = temp2;
		} else {
			listBets = new ArrayList<>();
		}
		if (FileHandler.serializableOpenAndReadFile("apostadores.dat") != null) {
			Object temp3 = FileHandler.serializableOpenAndReadFile("apostadores.dat");
			@SuppressWarnings("unchecked")
			ArrayList<GamblerDTO> temp4 = (ArrayList<GamblerDTO>) temp3;
			copyListGambler = temp4;
		} else {
			copyListGambler = new ArrayList<>();
		}
		
		
	}

	
	
}
