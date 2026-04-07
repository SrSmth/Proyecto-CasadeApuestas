package co.edu.unbosque.model.persistence;



public interface CRUDOperationToBet {

	public void create(int index,String... args); //
	
	public boolean updateForGambler(int indexGambler,int index,String ...newData);//

	public boolean update(int index ,String... newData); //

	public boolean delete(int index);  //
	
	public boolean deleteForGambler(int indexGambler,int index); //
	
	public String readByGambler(int index); //
	
	public String readAll(); //
	
	
	public String readByGamblerFull(int indexGambler); //

	public String readByGamblerExceptWin(int indexGambler); //
	
	public String betForClientAndHeadquarter(int index, String... args); //

	
	public int betTypeGame(); //
	
	public void updateCopy(); //
}
