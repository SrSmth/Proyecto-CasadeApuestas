package co.edu.unbosque.model;

public class GameDTO {

	private String nameGame;
	private String typeGame;
	private double gameBudget;
	
	public GameDTO() {
		// TODO Auto-generated constructor stub
	}

	public GameDTO(String nameGame, String typeGame, double gameBudget) {
		super();
		this.nameGame = nameGame;
		this.typeGame = typeGame;
		this.gameBudget = gameBudget;
	}

	public String getNameGame() {
		return nameGame;
	}

	public void setNameGame(String nameGame) {
		this.nameGame = nameGame;
	}

	public String getTypeGame() {
		return typeGame;
	}

	public void setTypeGame(String typeGame) {
		this.typeGame = typeGame;
	}

	public double getGameBudget() {
		return gameBudget;
	}

	public void setGameBudget(double gameBudget) {
		this.gameBudget = gameBudget;
	}

	@Override
	public String toString() {
		return "GameDTO [nameGame=" + nameGame + ", typeGame=" + typeGame + ", gameBudget=" + gameBudget + "]";
	}
	
	
	
}
