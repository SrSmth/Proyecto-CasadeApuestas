package co.edu.unbosque.view;

import java.util.Scanner;

public class Console {
	
private Scanner sc;
	
	public Console() {
		// TODO Auto-generated constructor stub
		
		sc = new Scanner(System.in);
	}
	
	public int readInt() {
		return sc.nextInt();
		
	}
	public long readLong() {
		return sc.nextLong();
	}
	
	public boolean readBoolean() {
		return sc.nextBoolean();
	}
	
	public double readDouble() {
		return sc.nextDouble();
		
	}
	
	public float readFloat() {
		return sc.nextFloat();
		
	}
	
	public String readLine() {
		return sc.nextLine();
		
	}
	
	public String readWord() {
		return sc.next();
		
	}
	
	public char reedCharacter() {
		return sc.next().charAt(0);
	}
	
	public void burnLine() {
		sc.nextLine();
	}
	
	public void printWithNewLine(String dato) {
		System.out.println(dato);
	}
	
	public void printInSameLine(String dato) {
		System.out.print(dato);
	}

}
