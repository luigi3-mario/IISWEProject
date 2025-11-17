package edu.westga.cs3211.p1.model.security;

import java.lang.reflect.Method;

import edu.westga.cs3211.p1.model.Crew.CrewMate;
import edu.westga.cs3211.p1.model.Crew.CrewMateRole;

public class CheckCredentials {
	
	private CrewMateRole clearanceLevel;

	public static CheckCredentials credentialsForAddStock = new CheckCredentials(CrewMateRole.CrewMate);
	
	public static CheckCredentials credentialsForReviewLog = new CheckCredentials(CrewMateRole.Quartermaster);
	
	public CheckCredentials(CrewMateRole clearanceLevel) {
		this.clearanceLevel = clearanceLevel;
	}
	
	public Boolean Check(CrewMate attemptingCrewMate) {
		if(this.clearanceLevel == CrewMateRole.CrewMate) {
			return true;
		}
		else {
			return this.clearanceLevel == attemptingCrewMate.getRole();
		}
	}
	
}
