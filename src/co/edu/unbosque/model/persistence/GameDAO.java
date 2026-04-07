package co.edu.unbosque.model.persistence;

import java.util.ArrayList;

import co.edu.unbosque.model.GameDTO;

public class GameDAO implements CRUDOperation {
	
	private ArrayList<GameDTO> listGames;

	private final String SERIAL_FILENAME = "juegos.dat";
	
	
	public GameDAO() {
		
		if (FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME) != null) {
			Object temp = FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME);
			@SuppressWarnings("unchecked")
			ArrayList<GameDTO> temp2 = (ArrayList<GameDTO>) temp;
			listGames = temp2;
		} else {
			listGames = new ArrayList<>();
		}
		
	}
	
	public void writeSerializable() {
		FileHandler.serializableOpenAndWriteFile(SERIAL_FILENAME, listGames);
	}

	
	
	
	
	
	@Override
	public void create(String... args) {
		
		GameDTO newGame = new GameDTO();
		newGame.setNameGame(args[0]);
		newGame.setTypeGame(args[1]);
		newGame.setGameBudget(Double.parseDouble(args[2]));
		listGames.add(newGame);
	
		writeSerializable();
		
	}

	@Override
	public boolean update(int index, String... newData) {
		
		if(index < 0 || index >= listGames.size()) {
			return false;
		}else {
			if(!newData[0].isBlank() || !newData[0].isEmpty()) {
				listGames.get(index).setNameGame(newData[0]);
			}
			if(!newData[1].isBlank() || !newData[1].isEmpty()) {
				listGames.get(index).setTypeGame(newData[1]);
			}
			try {
				if(!newData[2].isBlank() || !newData[2].isEmpty() || !newData[2].equals("")) {
					listGames.get(index).setGameBudget(Double.parseDouble(newData[2]));
				}
			} catch (NumberFormatException e) {
				// TODO: handle exception
			}
			writeSerializable();
			return true;
		}

	}

	@Override
	public boolean delete(int index) {
		if(index < 0 || index >= listGames.size()) {
			return false;
		} else {
			listGames.remove(index);
			writeSerializable();
			return true;
		}
	}

	@Override
	public String readAll() {
		String content = "";
		for (GameDTO s : listGames) {
			content += s.toString();
		}
		return content;
	}
	
	
	

	
	
	
}
