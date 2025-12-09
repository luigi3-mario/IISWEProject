package edu.westga.cs3211.p1.model.Crew;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * represents all crewMates on the ship
 * @version 17 Nov 2025
 * @author Cade Allred
 */
public class Crew {
	
	private Map<String, CrewMate> crewMates;
	
	/**
	 * do not use this. Use CurrentCrew.createCrew.
	 */
	public Crew() {
		this.crewMates = new HashMap<String, CrewMate>();
	}
	
	/**
	 * adds a new CrewMate to the Crew
	 * @param newCrewMate the new CrewMate
	 */
	public void addCrewMate(CrewMate newCrewMate) {
		this.crewMates.put(newCrewMate.getName(), newCrewMate);
	}
	
	/**
	 * gets the CrewMate with the specified name
	 * @param name the CrewMate's name
	 * @return the CrewMate
	 */
	public CrewMate getCrewMateByName(String name) {
		return this.crewMates.get(name);
	}
	
	/**
	 * gets a list of the CrewMates
	 * @return the CrewMates
	 */
	public List<CrewMate> getListOfCrewMates(){
		return new ArrayList<CrewMate>(this.crewMates.values());
	}
	
}
