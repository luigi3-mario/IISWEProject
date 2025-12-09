package p1.model.Security.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.cs3211.p1.model.Crew.CurrentCrew;
import edu.westga.cs3211.p1.model.security.SessionManager;

class TestSessionManager {
	
	private SessionManager sessionManager;

	@Test
	void testLogin() {
		final String incorrectPassword = "incorrectPassword";
		final String nonExistentCrewMate = "crewMate0";
		this.sessionManager = new SessionManager();
		assertFalse(this.sessionManager.tryLogin(CurrentCrew.crewMate1Name, incorrectPassword));
		assertFalse(this.sessionManager.tryLogin(nonExistentCrewMate, CurrentCrew.crewMate1Password));
		assert(this.sessionManager.tryLogin(CurrentCrew.crewMate1Name, CurrentCrew.crewMate1Password));
		assert(this.sessionManager.getSignedInCrewMate().getName().equals(CurrentCrew.crewMate1Name));
	}

}
