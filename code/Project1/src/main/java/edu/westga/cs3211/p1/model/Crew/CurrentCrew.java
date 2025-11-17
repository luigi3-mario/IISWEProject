package edu.westga.cs3211.p1.model.Crew;

public class CurrentCrew {
	private static final CrewMate crewMate1 = new CrewMate("crewMate1", "lol123", CrewMateRole.CrewMate);
	private static final CrewMate quarterMaster1 = new CrewMate("quarterMaster1", "uwu456", CrewMateRole.Quartermaster);
	
	public static Crew createCrew() {
		Crew currentCrew = new Crew();
		currentCrew.addCrewMate(crewMate1);
		currentCrew.addCrewMate(quarterMaster1);
		return currentCrew;
	}
}
