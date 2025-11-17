package edu.westga.cs3211.p1.model.Crew;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Collection;
import java.util.HashMap;

public class Crew{
	
	private Map<String, CrewMate> CrewMates;
	
	/**
	 * do not use this. Use CurrentCrew.createCrew.
	 */
	public Crew() {
		this.CrewMates = new HashMap<String, CrewMate>();
	}
	
	public void addCrewMate(CrewMate newCrewMate) {
		this.CrewMates.put(newCrewMate.getName(), newCrewMate);
	}
	
	public CrewMate getCrewMateByName(String name) {
		return this.CrewMates.get(name);
	}
	
}
