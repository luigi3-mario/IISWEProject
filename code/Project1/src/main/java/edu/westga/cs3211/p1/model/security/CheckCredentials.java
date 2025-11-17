package edu.westga.cs3211.p1.model.security;

import edu.westga.cs3211.p1.model.Crew.CrewMate;
import edu.westga.cs3211.p1.model.Crew.CrewMateRole;
/**
 * An object that checks whether a certain crewmate is allowed to take a certain actions
 * @version 17 nov 2025
 * @author Cade Allred
 */

public class CheckCredentials {
	
	public static final CheckCredentials CREDENTIALS_FOR_ADD_STOCK = new CheckCredentials(CrewMateRole.CrewMate);
	public static final CheckCredentials CREDENTIALS_FOR_REVIEW_LOG = new CheckCredentials(CrewMateRole.Quartermaster);
	
	private CrewMateRole clearanceLevel;
	
	/**
	 * Constructor for the CheckCredentials class
	 * @param clearanceLevel the Crewmate must have to pass the check.
	 */
	public CheckCredentials(CrewMateRole clearanceLevel) {
		this.clearanceLevel = clearanceLevel;
	}
	
	/**
	 * checks if the crewmate can perform the action
	 * @param attemptingCrewMate the crewMAte attempting the action
	 * @return true if the action is permissible
	 */
	public Boolean check(CrewMate attemptingCrewMate) {
		if (this.clearanceLevel == CrewMateRole.CrewMate) {
			return true;
		} else {
			return this.clearanceLevel == attemptingCrewMate.getRole();
		}
	}
	
}
