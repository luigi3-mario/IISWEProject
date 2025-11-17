package p1.model.Crew.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.cs3211.p1.model.Crew.Crew;
import edu.westga.cs3211.p1.model.Crew.CrewMateRole;
import edu.westga.cs3211.p1.model.Crew.CurrentCrew;

class testCrew {
	private static final Crew currentCrew = CurrentCrew.createCrew();
	
	@Test
	void testCorrectPassword() {
		assert(currentCrew.getCrewMateByName("crewMate1").checkPassword("lol123"));
	}
	
	@Test
	void testIncorrectPassword() {
		assertFalse(currentCrew.getCrewMateByName("quarterMaster1").checkPassword("lol123"));
	}
	
	@Test
	void testCrewName() {
		assert(currentCrew.getCrewMateByName("crewMate1").getName().equals("crewMate1"));
	}
	
	@Test
	void testCrewMateRole() {
		assert(currentCrew.getCrewMateByName("quarterMaster1").getRole().equals(CrewMateRole.Quartermaster));
	}

}
