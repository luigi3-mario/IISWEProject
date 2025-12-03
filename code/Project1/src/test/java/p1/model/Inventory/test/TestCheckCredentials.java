package p1.model.Inventory.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.cs3211.p1.model.Crew.CurrentCrew;
import edu.westga.cs3211.p1.model.security.CheckCredentials;

class TestCheckCredentials {

	@Test
	void testQuarterMasterCanAddStock() {
		assert(CheckCredentials.CREDENTIALS_FOR_ADD_STOCK.check(CurrentCrew.quarterMaster1));
	}
	
	@Test
	void testCrewMateCannotSeeLog() {
		assertFalse(CheckCredentials.CREDENTIALS_FOR_REVIEW_LOG.check(CurrentCrew.crewMate1));
	}

}
