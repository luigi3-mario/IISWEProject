package edu.westga.cs3211.p1.model.security;

import edu.westga.cs3211.p1.model.Crew.Crew;
import edu.westga.cs3211.p1.model.Crew.CrewMate;
import edu.westga.cs3211.p1.model.Crew.CurrentCrew;
/**
 * Checks login info
 * @author Cade Allred
 * @version 15 Nov 2025
 */

public class SessionManager {
	private Crew currentCrew;
	private CrewMate signedInCrewMate;
	
	/**
	 * Manages login and session
	 */
	public SessionManager() {
		this.currentCrew = CurrentCrew.createCrew();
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
	
	public CrewMate getSignedInCrewMate() {
		return this.signedInCrewMate;
	}
}
