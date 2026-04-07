package co.edu.unbosque.model.persistence;

import java.time.LocalDate;
import java.util.ArrayList;

import co.edu.unbosque.model.BetPlayDTO;

import co.edu.unbosque.model.GamblerDTO;
import co.edu.unbosque.model.HeadquarterDTO;

public class BetPlayDAO implements CRUDOperationToBet {

	private ArrayList<BetPlayDTO> listBetPlay;
	private ArrayList<GamblerDTO> copyListGambler;
	private ArrayList<HeadquarterDTO> copyHeadquarters;
	public final String SERIAL_FILENAME = "apuestas-betplay.dat";

	public BetPlayDAO() {
		copyHeadquarters = new ArrayList<>();
		copyListGambler = new ArrayList<>();
		listBetPlay = new ArrayList<>();

		if (FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME) != null) {
			Object temp = FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME);
			@SuppressWarnings("unchecked")
			ArrayList<BetPlayDTO> temp2 = (ArrayList<BetPlayDTO>) temp;
			listBetPlay = temp2;
		} else {
			listBetPlay = new ArrayList<>();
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
		FileHandler.serializableOpenAndWriteFile(SERIAL_FILENAME, listBetPlay);
	}

	@Override
	public void create(int index, String... args) {

		updateCopy();

		BetPlayDTO newBetPlay = new BetPlayDTO();

		String tempHead = copyListGambler.get(index).getHeadquarter();

		for (int i = 0; i < copyHeadquarters.size(); i++) {
			if (copyHeadquarters.get(i).getNameHeadquarters().equals(tempHead)) {
				newBetPlay.setNameHeadquarters(copyHeadquarters.get(i).getNameHeadquarters());
				break;
			}
		}

		newBetPlay.setIdentificationNumber(copyListGambler.get(index).getIdentificationNumber());
		LocalDate today = LocalDate.now();
		newBetPlay.setBetDay(today);
		newBetPlay.setBetValue(Double.parseDouble(args[0]));
		newBetPlay.setWinBet(false);
		newBetPlay.setScoreTeam1(Integer.parseInt(args[1]));
		newBetPlay.setScoreTeam2(Integer.parseInt(args[2]));
		newBetPlay.setScoreTeam3(Integer.parseInt(args[3]));
		newBetPlay.setScoreTeam4(Integer.parseInt(args[4]));
		newBetPlay.setScoreTeam5(Integer.parseInt(args[5]));
		newBetPlay.setScoreTeam6(Integer.parseInt(args[6]));
		newBetPlay.setScoreTeam7(Integer.parseInt(args[7]));
		newBetPlay.setScoreTeam8(Integer.parseInt(args[8]));
		newBetPlay.setScoreTeam9(Integer.parseInt(args[9]));
		newBetPlay.setScoreTeam10(Integer.parseInt(args[10]));
		newBetPlay.setScoreTeam11(Integer.parseInt(args[11]));
		newBetPlay.setScoreTeam12(Integer.parseInt(args[12]));
		newBetPlay.setScoreTeam13(Integer.parseInt(args[13]));
		newBetPlay.setScoreTeam14(Integer.parseInt(args[14]));
		newBetPlay.setScoreTeam15(Integer.parseInt(args[15]));
		newBetPlay.setScoreTeam16(Integer.parseInt(args[16]));
		newBetPlay.setScoreTeam17(Integer.parseInt(args[17]));
		newBetPlay.setScoreTeam18(Integer.parseInt(args[18]));
		newBetPlay.setScoreTeam19(Integer.parseInt(args[19]));
		newBetPlay.setScoreTeam20(Integer.parseInt(args[20]));
		newBetPlay.setScoreTeam21(Integer.parseInt(args[21]));
		newBetPlay.setScoreTeam22(Integer.parseInt(args[22]));
		newBetPlay.setScoreTeam23(Integer.parseInt(args[23]));
		newBetPlay.setScoreTeam24(Integer.parseInt(args[24]));
		newBetPlay.setScoreTeam25(Integer.parseInt(args[25]));
		newBetPlay.setScoreTeam26(Integer.parseInt(args[26]));
		newBetPlay.setScoreTeam27(Integer.parseInt(args[27]));
		newBetPlay.setScoreTeam28(Integer.parseInt(args[28]));

		listBetPlay.add(newBetPlay);
		writeSerializable();

	}

	public BetPlayDTO createForPolymorphism(int index, String... args) {

		updateCopy();

		BetPlayDTO newBetPlay = new BetPlayDTO();

		String tempHead = copyListGambler.get(index).getHeadquarter();

		for (int i = 0; i < copyHeadquarters.size(); i++) {
			if (copyHeadquarters.get(i).getNameHeadquarters().equals(tempHead)) {
				newBetPlay.setNameHeadquarters(copyHeadquarters.get(i).getNameHeadquarters());
				break;
			}
		}

		newBetPlay.setIdentificationNumber(copyListGambler.get(index).getIdentificationNumber());
		LocalDate today = LocalDate.now();
		newBetPlay.setBetDay(today);
		newBetPlay.setBetValue(Double.parseDouble(args[0]));
		newBetPlay.setWinBet(false);
		newBetPlay.setScoreTeam1(Integer.parseInt(args[1]));
		newBetPlay.setScoreTeam2(Integer.parseInt(args[2]));
		newBetPlay.setScoreTeam3(Integer.parseInt(args[3]));
		newBetPlay.setScoreTeam4(Integer.parseInt(args[4]));
		newBetPlay.setScoreTeam5(Integer.parseInt(args[5]));
		newBetPlay.setScoreTeam6(Integer.parseInt(args[6]));
		newBetPlay.setScoreTeam7(Integer.parseInt(args[7]));
		newBetPlay.setScoreTeam8(Integer.parseInt(args[8]));
		newBetPlay.setScoreTeam9(Integer.parseInt(args[9]));
		newBetPlay.setScoreTeam10(Integer.parseInt(args[10]));
		newBetPlay.setScoreTeam11(Integer.parseInt(args[11]));
		newBetPlay.setScoreTeam12(Integer.parseInt(args[12]));
		newBetPlay.setScoreTeam13(Integer.parseInt(args[13]));
		newBetPlay.setScoreTeam14(Integer.parseInt(args[14]));
		newBetPlay.setScoreTeam15(Integer.parseInt(args[15]));
		newBetPlay.setScoreTeam16(Integer.parseInt(args[16]));
		newBetPlay.setScoreTeam17(Integer.parseInt(args[17]));
		newBetPlay.setScoreTeam18(Integer.parseInt(args[18]));
		newBetPlay.setScoreTeam19(Integer.parseInt(args[19]));
		newBetPlay.setScoreTeam20(Integer.parseInt(args[20]));
		newBetPlay.setScoreTeam21(Integer.parseInt(args[21]));
		newBetPlay.setScoreTeam22(Integer.parseInt(args[22]));
		newBetPlay.setScoreTeam23(Integer.parseInt(args[23]));
		newBetPlay.setScoreTeam24(Integer.parseInt(args[24]));
		newBetPlay.setScoreTeam25(Integer.parseInt(args[25]));
		newBetPlay.setScoreTeam26(Integer.parseInt(args[26]));
		newBetPlay.setScoreTeam27(Integer.parseInt(args[27]));
		newBetPlay.setScoreTeam28(Integer.parseInt(args[28]));

		return newBetPlay;

	}

	@Override
	public boolean update(int index, String... newData) {

		updateCopy();

		if (index < 0 || index >= listBetPlay.size()) {
			return false;
		} else {

			LocalDate today = LocalDate.now();
			listBetPlay.get(index).setBetDay(today);

			if (!newData[0].isBlank() || !newData[0].isEmpty() || !newData[0].equals("")) {
				try {
					listBetPlay.get(index).setBetValue(Double.parseDouble(newData[1]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}
			}
			if (!newData[1].isBlank() || !newData[1].isEmpty() || !newData[1].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam1(Integer.parseInt(newData[1]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[2].isBlank() || !newData[2].isEmpty() || !newData[2].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam2(Integer.parseInt(newData[2]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[3].isBlank() || !newData[3].isEmpty() || !newData[3].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam3(Integer.parseInt(newData[3]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[4].isBlank() || !newData[4].isEmpty() || !newData[4].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam4(Integer.parseInt(newData[4]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[5].isBlank() || !newData[5].isEmpty() || !newData[5].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam5(Integer.parseInt(newData[5]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[6].isBlank() || !newData[6].isEmpty() || !newData[6].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam6(Integer.parseInt(newData[6]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[7].isBlank() || !newData[7].isEmpty() || !newData[7].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam7(Integer.parseInt(newData[7]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[8].isBlank() || !newData[8].isEmpty() || !newData[8].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam8(Integer.parseInt(newData[8]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[9].isBlank() || !newData[9].isEmpty() || !newData[9].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam9(Integer.parseInt(newData[9]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[10].isBlank() || !newData[10].isEmpty() || !newData[10].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam10(Integer.parseInt(newData[10]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[11].isBlank() || !newData[11].isEmpty() || !newData[11].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam11(Integer.parseInt(newData[11]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[12].isBlank() || !newData[12].isEmpty() || !newData[12].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam12(Integer.parseInt(newData[12]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[13].isBlank() || !newData[13].isEmpty() || !newData[13].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam13(Integer.parseInt(newData[13]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[14].isBlank() || !newData[14].isEmpty() || !newData[14].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam14(Integer.parseInt(newData[14]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[15].isBlank() || !newData[15].isEmpty() || !newData[15].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam15(Integer.parseInt(newData[15]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[16].isBlank() || !newData[16].isEmpty() || !newData[16].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam16(Integer.parseInt(newData[16]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[17].isBlank() || !newData[17].isEmpty() || !newData[17].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam17(Integer.parseInt(newData[17]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[18].isBlank() || !newData[18].isEmpty() || !newData[18].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam18(Integer.parseInt(newData[18]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[19].isBlank() || !newData[19].isEmpty() || !newData[19].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam19(Integer.parseInt(newData[19]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}

			if (!newData[20].isBlank() || !newData[20].isEmpty() || !newData[20].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam20(Integer.parseInt(newData[20]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[21].isBlank() || !newData[21].isEmpty() || !newData[21].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam21(Integer.parseInt(newData[21]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[22].isBlank() || !newData[22].isEmpty() || !newData[22].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam22(Integer.parseInt(newData[22]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[23].isBlank() || !newData[23].isEmpty() || !newData[23].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam23(Integer.parseInt(newData[23]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[24].isBlank() || !newData[24].isEmpty() || !newData[24].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam24(Integer.parseInt(newData[24]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}

			if (!newData[25].isBlank() || !newData[25].isEmpty() || !newData[25].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam25(Integer.parseInt(newData[24]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[26].isBlank() || !newData[26].isEmpty() || !newData[26].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam26(Integer.parseInt(newData[26]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[27].isBlank() || !newData[27].isEmpty() || !newData[27].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam27(Integer.parseInt(newData[27]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[28].isBlank() || !newData[28].isEmpty() || !newData[28].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam28(Integer.parseInt(newData[28]));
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
		if (index < 0 || index >= listBetPlay.size()) {
			return false;
		} else {
			listBetPlay.remove(index);
			writeSerializable();
			return true;
		}
	}

	@Override
	public String readAll() {
		int index = 0;
		String content = "";
		for (BetPlayDTO s : listBetPlay) {
			content += index + ". " + s.toString();
			index++;

		}
		return content;
	}

	@Override
	public boolean updateForGambler(int indexGambler, int index, String... newData) {
		updateCopy();

		if (index < 0 || index >= listBetPlay.size()) {
			return false;
		} else if (copyListGambler.get(indexGambler).getIdentificationNumber() != listBetPlay.get(index)
				.getIdentificationNumber()) {
			return false;

		} else {

			LocalDate today = LocalDate.now();
			listBetPlay.get(index).setBetDay(today);

			if (!newData[0].isBlank() || !newData[0].isEmpty() || !newData[0].equals("")) {
				try {
					listBetPlay.get(index).setBetValue(Double.parseDouble(newData[1]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}
			}
			if (!newData[1].isBlank() || !newData[1].isEmpty() || !newData[1].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam1(Integer.parseInt(newData[1]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[2].isBlank() || !newData[2].isEmpty() || !newData[2].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam2(Integer.parseInt(newData[2]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[3].isBlank() || !newData[3].isEmpty() || !newData[3].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam3(Integer.parseInt(newData[3]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[4].isBlank() || !newData[4].isEmpty() || !newData[4].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam4(Integer.parseInt(newData[4]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[5].isBlank() || !newData[5].isEmpty() || !newData[5].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam5(Integer.parseInt(newData[5]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[6].isBlank() || !newData[6].isEmpty() || !newData[6].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam6(Integer.parseInt(newData[6]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[7].isBlank() || !newData[7].isEmpty() || !newData[7].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam7(Integer.parseInt(newData[7]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[8].isBlank() || !newData[8].isEmpty() || !newData[8].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam8(Integer.parseInt(newData[8]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[9].isBlank() || !newData[9].isEmpty() || !newData[9].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam9(Integer.parseInt(newData[9]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[10].isBlank() || !newData[10].isEmpty() || !newData[10].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam10(Integer.parseInt(newData[10]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[11].isBlank() || !newData[11].isEmpty() || !newData[11].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam11(Integer.parseInt(newData[11]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[12].isBlank() || !newData[12].isEmpty() || !newData[12].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam12(Integer.parseInt(newData[12]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[13].isBlank() || !newData[13].isEmpty() || !newData[13].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam13(Integer.parseInt(newData[13]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[14].isBlank() || !newData[14].isEmpty() || !newData[14].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam14(Integer.parseInt(newData[14]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[15].isBlank() || !newData[15].isEmpty() || !newData[15].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam15(Integer.parseInt(newData[15]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[16].isBlank() || !newData[16].isEmpty() || !newData[16].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam16(Integer.parseInt(newData[16]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[17].isBlank() || !newData[17].isEmpty() || !newData[17].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam17(Integer.parseInt(newData[17]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[18].isBlank() || !newData[18].isEmpty() || !newData[18].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam18(Integer.parseInt(newData[18]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[19].isBlank() || !newData[19].isEmpty() || !newData[19].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam19(Integer.parseInt(newData[19]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}

			if (!newData[20].isBlank() || !newData[20].isEmpty() || !newData[20].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam20(Integer.parseInt(newData[20]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[21].isBlank() || !newData[21].isEmpty() || !newData[21].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam21(Integer.parseInt(newData[21]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[22].isBlank() || !newData[22].isEmpty() || !newData[22].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam22(Integer.parseInt(newData[22]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[23].isBlank() || !newData[23].isEmpty() || !newData[23].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam23(Integer.parseInt(newData[23]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[24].isBlank() || !newData[24].isEmpty() || !newData[24].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam24(Integer.parseInt(newData[24]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}

			if (!newData[25].isBlank() || !newData[25].isEmpty() || !newData[25].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam25(Integer.parseInt(newData[24]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[26].isBlank() || !newData[26].isEmpty() || !newData[26].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam26(Integer.parseInt(newData[26]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[27].isBlank() || !newData[27].isEmpty() || !newData[27].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam27(Integer.parseInt(newData[27]));
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}

			}
			if (!newData[28].isBlank() || !newData[28].isEmpty() || !newData[28].equals("")) {
				try {
					listBetPlay.get(index).setScoreTeam28(Integer.parseInt(newData[28]));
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

		if (index < 0 || index >= listBetPlay.size()) {
			return false;
		} else if (copyListGambler.get(indexGambler).getIdentificationNumber() != listBetPlay.get(index)
				.getIdentificationNumber()) {
			return false;
		} else {
			listBetPlay.remove(index);
			writeSerializable();
			return true;
		}
	}

	@Override
	public String readByGambler(int index) {
		updateCopy();

		String content = "";
		for (int i = 0; i < listBetPlay.size(); i++) {
			BetPlayDTO s = listBetPlay.get(i);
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
		for (int i = 0; i < listBetPlay.size(); i++) {
			BetPlayDTO s = listBetPlay.get(i);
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
		for (int i = 0; i < listBetPlay.size(); i++) {
			BetPlayDTO s = listBetPlay.get(i);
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

		for (int i = 0; i < listBetPlay.size(); i++) {
			BetPlayDTO s = listBetPlay.get(i);

			if (copyListGambler.get(index).getIdentificationNumber() == listBetPlay.get(i).getIdentificationNumber()
					&& args[0].equals(listBetPlay.get(i).getNameHeadquarters())) {
				content += s.toString();
			}
		}
		return content;
	}

	@Override
	public int betTypeGame() {
		updateCopy();

		int totalTypeGame = listBetPlay.size() + 1;

		return totalTypeGame;
	}

	@Override
	public void updateCopy() {
		if (FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME) != null) {
			Object temp = FileHandler.serializableOpenAndReadFile(SERIAL_FILENAME);
			@SuppressWarnings("unchecked")
			ArrayList<BetPlayDTO> temp2 = (ArrayList<BetPlayDTO>) temp;
			listBetPlay = temp2;
		} else {
			listBetPlay = new ArrayList<>();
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
