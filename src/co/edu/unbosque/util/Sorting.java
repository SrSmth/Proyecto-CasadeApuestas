package co.edu.unbosque.util;

import java.util.ArrayList;

import co.edu.unbosque.model.BetDTO;

public class Sorting {

	public static ArrayList<BetDTO> InsertionSortPromedio(ArrayList<BetDTO> datos,

			boolean ascendentes) {

			for (int i = 1; i < datos.size(); ++i) {

			BetDTO key = datos.get(i);

			int j = i - 1;


			if(ascendentes) {

			while (j >= 0 && datos.get(j).getIdentificationNumber() > key.getIdentificationNumber()) {

			datos.set(i + 1, datos.get(i));

			j = j - 1;

			}

			datos.set(j + 1, key);

			}else {

			while (j <= 0 && datos.get(j).getIdentificationNumber() < key.getIdentificationNumber()) {

			datos.set(i + 1, datos.get(i));

			j = j - 1;

			}

			datos.set(j + 1, key);

			}


			}



			return datos;

			}
	
}
