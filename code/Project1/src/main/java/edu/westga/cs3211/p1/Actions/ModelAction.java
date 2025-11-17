package edu.westga.cs3211.p1.Actions;

import java.lang.reflect.Method;

import edu.westga.cs3211.p1.model.Crew.CrewMate;
import edu.westga.cs3211.p1.model.Crew.CrewMateRole;

public class ModelAction {

	private Method execute;
	
	public Method getExecute() {
		return this.execute;
	}
	
	private CrewMateRole clearanceLevel;
	
	public ModelAction(Method execute, CrewMateRole clearanceLevel) {
		this.execute = execute;
		this.clearanceLevel = clearanceLevel;
	}
	
	public Boolean isActionAllowed(CrewMate attemptingCrewMate) {
		if(this.clearanceLevel == CrewMateRole.CrewMate) {
			return true;
		}
		else{
			return this.clearanceLevel == attemptingCrewMate.getRole(); 
		}
	}
}
