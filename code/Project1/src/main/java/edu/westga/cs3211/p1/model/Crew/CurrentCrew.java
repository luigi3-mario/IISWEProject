package edu.westga.cs3211.p1.model.Crew;

/**
 * holds the credentials for the ship's crew
 */

public class CurrentCrew {
	public static final String crewMate1Name = "crewMate1";
	public static final String crewMate1Password = "lol123";
	public static final String quarterMaster1Name = "quarterMaster1";
	public static final String quarterMaster1Password = "uwu456";
	
	public static final CrewMate crewMate1 = new CrewMate(crewMate1Name, crewMate1Password, CrewMateRole.CrewMate);
	public static final CrewMate quarterMaster1 = new CrewMate(quarterMaster1Name, quarterMaster1Password, CrewMateRole.Quartermaster);
	
	public static Crew createCrew() {
		Crew currentCrew = new Crew();
		currentCrew.addCrewMate(crewMate1);
		currentCrew.addCrewMate(quarterMaster1);
		return currentCrew;
	}
}
