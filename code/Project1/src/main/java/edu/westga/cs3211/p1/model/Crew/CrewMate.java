package edu.westga.cs3211.p1.model.Crew;

/**
 * Class that represents the CrewMates on the ship
 * @version 17 Nov 2025
 * @author Cade Allred
 */
public class CrewMate {
	private CrewMateRole role;
	private String name;
	private String password;
	/**
	 * Constructor for the CrewMate class
	 * @param name the CrewMAte's name
	 * @param password the CrewMate's password
	 * @param role the CrewMate's role
	 */
	
	public CrewMate(String name, String password, CrewMateRole role) {
		this.name = name;
		this.password = password;
		this.role = role;
	}
	
	/**
	 * gets the role
	 * @return the role
	 */
	public CrewMateRole getRole() {
		return this.role;
	}
	
	/**
	 * gets the name
	 * @return the name
	 */
	public String getName() {
		return this.name;
	}
	
	/**
	 * checks if the inputPassword is the same as the crewMate's password
	 * @param inputPassword the password that has been put inS
	 * @return true if password is correct, otherwise false
	 */
	public Boolean checkPassword(String inputPassword) {
		return this.password.equals(inputPassword);
	}
}
