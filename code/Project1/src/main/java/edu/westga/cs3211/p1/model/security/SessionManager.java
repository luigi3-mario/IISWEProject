package edu.westga.cs3211.p1.model.security;

import java.util.ArrayList;
import java.util.List;

import edu.westga.cs3211.p1.model.Crew.Crew;
import edu.westga.cs3211.p1.model.Crew.CrewMate;
import edu.westga.cs3211.p1.model.Crew.CurrentCrew;
import edu.westga.cs3211.p1.model.Inventory.Compartment;
import edu.westga.cs3211.p1.model.Inventory.Inventory;
/**
 * Checks login info
 * @author Cade Allred
 * @version 15 Nov 2025
 */

public class SessionManager {
	private Crew currentCrew;
	private CrewMate signedInCrewMate;
	private Inventory currentInventory;
	
	/**
	 * Manages login and session
	 */
	public SessionManager() {
		this.currentCrew = CurrentCrew.createCrew();
		List<Compartment> compartments = new ArrayList<Compartment>();
		compartments.add(new Compartment("F Comp", 20, true, false));
		compartments.add(new Compartment("L Comp", 50, false, true));
		compartments.add(new Compartment("FL Comp", 40, true, true));
		compartments.add(new Compartment("Basic Comp", 20, false, false));
		this.currentInventory = new Inventory(compartments);
	}
	
	/**
	 * tries to login with the user name and password
	 * @param username the username that was put in
	 * @param password the password that was put in
	 * @return true if the CrewMate's password is correct, otherwise false
	 */
	public Boolean tryLogin(String username, String password) {
		try {
			CrewMate crewMateTryingToLogin = this.currentCrew.getCrewMateByName(username);
			Boolean isPasswordCorrect = crewMateTryingToLogin.checkPassword(password);
			if(isPasswordCorrect) {
				this.signedInCrewMate = this.currentCrew.getCrewMateByName(username);
			}
			return isPasswordCorrect;
		} catch (NullPointerException exception) {
			return false;
		}
	}
	
	/**
	 * Gets the current session's crewmate.
	 * @return currently logged in CrewMate
	 */
	public CrewMate getSignedInCrewMate() {
		return this.signedInCrewMate;
	}
	
	/**
	 * Gets the current session's inventory.
	 * @return Inventory of this session
	 */
	public Inventory getInventory() {
		return this.currentInventory;
	}
}
