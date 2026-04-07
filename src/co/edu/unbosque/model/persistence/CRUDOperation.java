package co.edu.unbosque.model.persistence;

public interface CRUDOperation {

	public void create(String... args);

	public boolean update(int index, String... newData);
	
	public boolean delete(int index);
	
	public String readAll();

	
}
